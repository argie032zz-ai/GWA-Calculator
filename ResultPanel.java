import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class ResultPanel extends JPanel {

    private final JLabel gwaLabel;
    private final JLabel unitsLabel;
    private final JLabel countLabel;

    public ResultPanel() {
        super(new BorderLayout());
        setBackground(Theme.BG_DARK);
        setBorder(new EmptyBorder(14, 0, 0, 0));

        JPanel card = new JPanel(new GridLayout(1, 3));
        card.setBackground(Theme.BG_PANEL);
        card.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(14, 20, 14, 20)
        ));

        //GWA block
        gwaLabel = new JLabel("0.0000");
        gwaLabel.setFont(Theme.FONT_GWA);
        gwaLabel.setForeground(Theme.ACCENT);
        card.add(makeBlock("GWA", gwaLabel));

        //total Units block
        unitsLabel = new JLabel("0");
        unitsLabel.setFont(Theme.FONT_STAT);
        unitsLabel.setForeground(Theme.TEXT_PRIMARY);
        card.add(makeBlock("Total Units", unitsLabel));

        //subject Count block
        countLabel = new JLabel("0");
        countLabel.setFont(Theme.FONT_STAT);
        countLabel.setForeground(Theme.TEXT_PRIMARY);
        card.add(makeBlock("Subjects", countLabel));

        add(card, BorderLayout.CENTER);
    }

    public void update(java.util.List<Subject> subjects) {
        int n = subjects.size();
        countLabel.setText(String.valueOf(n));

        if (n == 0) {
            gwaLabel.setText("0.0000");
            gwaLabel.setForeground(Theme.ACCENT);
            unitsLabel.setText("0");
            return;
        }

        double totalUnits    = subjects.stream().mapToDouble(Subject::getUnits).sum();
        double totalWeighted = subjects.stream().mapToDouble(Subject::getWeightedGrade).sum();
        double gwa           = totalWeighted / totalUnits;

        unitsLabel.setText(String.format("%.0f", totalUnits));
        gwaLabel.setText(String.format("%.4f", gwa));
        gwaLabel.setForeground(gwa <= 1.5 ? Theme.SUCCESS : gwa <= 2.5 ? Theme.ACCENT : Theme.DANGER);
    }

    private JPanel makeBlock(String title, JLabel valueLabel) {
        JPanel block = new JPanel(new BorderLayout(0, 2));
        block.setBackground(Theme.BG_PANEL);
        block.setBorder(new EmptyBorder(0, 0, 0, 20));

        JLabel lbl = UIFactory.makeLabel(title);
        lbl.setFont(Theme.FONT_BOLD);

        block.add(lbl, BorderLayout.NORTH);
        block.add(valueLabel, BorderLayout.CENTER);
        return block;
    }
}
