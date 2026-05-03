import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class TitlePanel extends JPanel {

    public TitlePanel() {
        setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));
        setBackground(Theme.BG_DARK);
        setBorder(new EmptyBorder(0, 0, 18, 0));

        JLabel icon = new JLabel("\uD83C\uDF93");
        icon.setFont(Theme.FONT_ICON);

        JLabel title = new JLabel("GWA Calculator");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.TEXT_PRIMARY);

        JLabel sub = new JLabel("   General Weighted Average");
        sub.setFont(Theme.FONT_LABEL);
        sub.setForeground(Theme.TEXT_MUTED);

        add(icon);
        add(title);
        add(sub);
    }
}
