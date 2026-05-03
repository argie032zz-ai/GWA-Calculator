import javax.swing.*;
import javax.swing.filechooser.*;
import java.awt.*;
import java.io.*;
import java.time.*;
import java.time.format.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    private final Component parent;

    public FileHandler(Component parent) {
        this.parent = parent;
    }

    //save
    public void save(List<Subject> subjects) {
        if (subjects.isEmpty()) {
            error("Nothing to save! Add some subjects first."); return;
        }

        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("Save GWA Data");
        fc.setFileFilter(new FileNameExtensionFilter("Text Files (*.txt)", "txt"));
        fc.setSelectedFile(new File("gwa_data.txt"));
        if (fc.showSaveDialog(parent) != JFileChooser.APPROVE_OPTION) return;

        File file = fc.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".txt"))
            file = new File(file.getAbsolutePath() + ".txt");

        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            pw.println("# GWA Calculator Save File");
            pw.println("# Saved: " + LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            pw.println("# Format: SubjectName|Units|Grade");
            pw.println();

            for (Subject s : subjects)
                pw.printf("%s|%.0f|%.2f%n", s.getName(), s.getUnits(), s.getGrade());

            pw.println();
            double totalUnits = subjects.stream().mapToDouble(Subject::getUnits).sum();
            double gwa = subjects.stream().mapToDouble(Subject::getWeightedGrade).sum()
                                / totalUnits;
            pw.println("# --- Summary ---");
            pw.printf("# Subjects   : %d%n", subjects.size());
            pw.printf("# Total Units: %.0f%n", totalUnits);
            pw.printf("# GWA        : %.4f%n", gwa);

            JOptionPane.showMessageDialog(parent,
                "Saved to:\n" + file.getAbsolutePath(),
                "Saved", JOptionPane.INFORMATION_MESSAGE);

        } catch (IOException ex) {
            error("Could not save file:\n" + ex.getMessage());
        }
    }

    //load
    public List<Subject> load() {
        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("Load GWA Data");
        fc.setFileFilter(new FileNameExtensionFilter("Text Files (*.txt)", "txt"));
        if (fc.showOpenDialog(parent) != JFileChooser.APPROVE_OPTION) return null;

        File file = fc.getSelectedFile();
        List<Subject> loaded = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNum = 0;
            while ((line = br.readLine()) != null) {
                lineNum++;
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;

                String[] parts = line.split("\\|");
                if (parts.length != 3) {
                    error("Bad format on line " + lineNum + ":\n\"" + line
                        + "\"\nExpected: SubjectName|Units|Grade");
                    return null;
                }

                double units, grade;
                try { units = Double.parseDouble(parts[1].trim()); }
                catch (NumberFormatException e) {
                    error("Invalid units on line " + lineNum + ": \"" + parts[1] + "\"");
                    return null;
                }
                try { grade = Double.parseDouble(parts[2].trim()); }
                catch (NumberFormatException e) {
                    error("Invalid grade on line " + lineNum + ": \"" + parts[2] + "\"");
                    return null;
                }

                loaded.add(new Subject(parts[0].trim(), units, grade));
            }
        } catch (IOException ex) {
            error("Could not read file:\n" + ex.getMessage());
            return null;
        }

        if (loaded.isEmpty()) {
            error("No valid subject data found in the file."); return null;
        }

        JOptionPane.showMessageDialog(parent,
            "Loaded " + loaded.size() + " subject(s) from:\n" + file.getName(),
            "Loaded", JOptionPane.INFORMATION_MESSAGE);
        return loaded;
    }

    private void error(String msg) {
        JOptionPane.showMessageDialog(parent, msg, "File Error", JOptionPane.ERROR_MESSAGE);
    }
}
