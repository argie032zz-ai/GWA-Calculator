import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class InputPanel extends JPanel {
    public interface InputListener {
        void onAdd(String name, double units, double grade);
    }

    private final JTextField nameField;
    private final JTextField unitsField;
    private final JTextField gradeField;
    private final JButton addButton;
    private InputListener listener;

    public InputPanel() {
        super(new GridBagLayout());
        setBackground(Theme.BG_PANEL);
        setBorder(javax.swing.BorderFactory.createCompoundBorder(
            new javax.swing.border.LineBorder(Theme.BORDER_COLOR, 1, true),
            new javax.swing.border.EmptyBorder(16, 18, 16, 18)
        ));

        nameField  = UIFactory.makeTextField("e.g. Mathematics");
        unitsField = UIFactory.makeTextField("e.g. 3");
        gradeField = UIFactory.makeTextField("e.g. 1.25");
        addButton  = UIFactory.makeButton("+ Add", Theme.ACCENT, Theme.BG_DARK);

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(4, 6, 4, 6);
        gc.fill   = GridBagConstraints.HORIZONTAL;
        gc.anchor = GridBagConstraints.WEST;

        //row 0 — labels
        gc.gridy = 0;
        gc.gridx = 0; gc.weightx = 0.5; add(UIFactory.makeLabel("Subject Name"), gc);
        gc.gridx = 1; gc.weightx = 0.15; add(UIFactory.makeLabel("Units"), gc);
        gc.gridx = 2; gc.weightx = 0.15; add(UIFactory.makeLabel("Grade"), gc);
        gc.gridx = 3; gc.weightx = 0.2; add(new JLabel(""), gc);

        //row 1 — inputs
        gc.gridy = 1;
        gc.gridx = 0; gc.weightx = 0.5; add(nameField, gc);
        gc.gridx = 1; gc.weightx = 0.15; add(unitsField, gc);
        gc.gridx = 2; gc.weightx = 0.15; add(gradeField, gc);
        gc.gridx = 3; gc.weightx = 0.2; add(addButton, gc);

        addButton.addActionListener(e -> fireAdd());
        gradeField.addActionListener(e -> fireAdd());
    }

    public void setInputListener(InputListener l) { this.listener = l; }

    //clear all then return focus to name field
    public void clearFields() {
        nameField.setText("");
        unitsField.setText("");
        gradeField.setText("");
        nameField.requestFocus();
    }

    private void fireAdd() {
        if (listener == null) return;

        String name = nameField.getText().trim();
        String uText = unitsField.getText().trim();
        String gText = gradeField.getText().trim();

        if (name.isEmpty() || uText.isEmpty() || gText.isEmpty()) {
            error("Please fill in all fields."); return;
        }

        double units, grade;
        try { units = Double.parseDouble(uText); }
        catch (NumberFormatException ex) { error("Units must be a number (e.g. 3)."); return; }

        try { grade = Double.parseDouble(gText); }
        catch (NumberFormatException ex) { error("Grade must be a number (e.g. 1.25)."); return; }

        if (units <= 0) { error("Units must be greater than 0."); return; }

        if (grade < 1.0 || grade > 5.0) {
            int ok = JOptionPane.showConfirmDialog(this,
                "Grade " + grade + " is outside the typical 1.0–5.0 range.\nAdd anyway?",
                "Unusual Grade", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (ok != JOptionPane.YES_OPTION) return;
        }

        listener.onAdd(name, units, grade);
    }

    private void error(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Input Error", JOptionPane.ERROR_MESSAGE);
    }
}
