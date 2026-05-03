import javax.swing.*;

public class GWAWindow extends JFrame {
    public GWAWindow() {
        super("GWA Calculator");
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) {}
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        add(new GWAPanel());
        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GWAWindow().setVisible(true));
    }
}
