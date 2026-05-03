import javax.swing.*;
import java.awt.*;

public class ButtonBar extends JPanel {

    private final JButton removeButton;
    private final JButton clearButton;
    private final JButton saveButton;
    private final JButton loadButton;

    public ButtonBar() {
        super(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        setBackground(Theme.BG_DARK);

        loadButton = UIFactory.makeButton("Load", Theme.BTN_LOAD_BG, Theme.ACCENT);
        saveButton = UIFactory.makeButton("Save", Theme.BTN_SAVE_BG, Theme.BTN_SAVE_FG);
        clearButton = UIFactory.makeButton("Clear All", Theme.BG_INPUT, Theme.TEXT_MUTED);
        removeButton = UIFactory.makeButton("Remove Selected", Theme.DANGER, Color.WHITE);

        add(loadButton);
        add(saveButton);
        add(clearButton);
        add(removeButton);
    }

    public void onRemove(Runnable r) { removeButton.addActionListener(e -> r.run()); }
    public void onClear(Runnable r) { clearButton.addActionListener(e -> r.run()); }
    public void onSave(Runnable r) { saveButton.addActionListener(e -> r.run()); }
    public void onLoad(Runnable r) { loadButton.addActionListener(e -> r.run()); }
}
