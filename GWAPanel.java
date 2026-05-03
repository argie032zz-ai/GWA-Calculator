import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class GWAPanel extends JPanel {

    private final List<Subject> subjects = new ArrayList<>();

    // sub-panels
    private final InputPanel inputPanel;
    private final ButtonBar buttonBar;
    private final SubjectTablePanel tablePanel;
    private final ResultPanel resultPanel;
    private final FileHandler fileHandler;

    public GWAPanel() {
        setBackground(Theme.BG_DARK);
        setPreferredSize(new Dimension(740, 660));
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(24, 24, 24, 24));

        // sub-panels
        inputPanel = new InputPanel();
        buttonBar = new ButtonBar();
        tablePanel = new SubjectTablePanel();
        resultPanel = new ResultPanel();
        fileHandler = new FileHandler(this);

        // Layout
        add(new TitlePanel(), BorderLayout.NORTH);
        add(buildCenterPanel(), BorderLayout.CENTER);
        add(resultPanel, BorderLayout.SOUTH);

        // Wire events
        inputPanel.setInputListener(this::handleAdd);
        buttonBar.onRemove(this::handleRemove);
        buttonBar.onClear(this::handleClear);
        buttonBar.onSave(() -> fileHandler.save(subjects));
        buttonBar.onLoad(this::handleLoad);
    }

    //layout helper for center panel (input ug table)
    private JPanel buildCenterPanel() {
        JPanel top = new JPanel(new BorderLayout(0, 10));
        top.setBackground(Theme.BG_DARK);
        top.add(inputPanel, BorderLayout.CENTER);
        top.add(buttonBar,  BorderLayout.SOUTH);

        JPanel center = new JPanel(new BorderLayout(0, 10));
        center.setBackground(Theme.BG_DARK);
        center.add(top,        BorderLayout.NORTH);
        center.add(tablePanel, BorderLayout.CENTER);
        return center;
    }

    //handlers for button actions
    private void handleAdd(String name, double units, double grade) {
        subjects.add(new Subject(name, units, grade));
        tablePanel.getModel().addSubject(subjects.size(),
                                         subjects.get(subjects.size() - 1));
        inputPanel.clearFields();
        resultPanel.update(subjects);
    }

    private void handleRemove() {
        int row = tablePanel.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this,
                "Please select a row to remove.",
                "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        subjects.remove(row);
        tablePanel.getModel().reload(subjects);
        resultPanel.update(subjects);
    }

    private void handleClear() {
        if (subjects.isEmpty()) return;
        int ok = JOptionPane.showConfirmDialog(this,
            "Clear all subjects?", "Confirm Clear",
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (ok == JOptionPane.YES_OPTION) {
            subjects.clear();
            tablePanel.getModel().reload(subjects);
            resultPanel.update(subjects);
        }
    }

    private void handleLoad() {
        List<Subject> loaded = fileHandler.load();
        if (loaded == null) return; // cancelled or error

        if (!subjects.isEmpty()) {
            int ok = JOptionPane.showConfirmDialog(this,
                "This will replace your current " + subjects.size() + " subject(s).\nContinue?",
                "Replace Current Data?", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (ok != JOptionPane.YES_OPTION) return;
        }

        subjects.clear();
        subjects.addAll(loaded);
        tablePanel.getModel().reload(subjects);
        resultPanel.update(subjects);
    }
}
