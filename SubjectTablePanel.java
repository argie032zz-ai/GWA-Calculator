import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;

public class SubjectTablePanel extends JPanel {

    private final JTable table;
    private final SubjectTableModel model;

    public SubjectTablePanel() {
        super(new BorderLayout());
        setBackground(Theme.BG_DARK);

        model = new SubjectTableModel();
        table = new JTable(model);
        styleTable();

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBackground(Theme.BG_PANEL);
        scroll.getViewport().setBackground(Theme.BG_PANEL);
        scroll.setBorder(new LineBorder(Theme.BORDER_COLOR, 1, true));
        scroll.setPreferredSize(new Dimension(0, 220));

        add(scroll, BorderLayout.CENTER);
    }

    //return the table model for data manipulation
    public SubjectTableModel getModel() { return model; }

    //return the selected row index for removal
    public int getSelectedRow() { return table.getSelectedRow(); }

    private void styleTable() {
        table.setBackground(Theme.BG_PANEL);
        table.setForeground(Theme.TEXT_PRIMARY);
        table.setFont(Theme.FONT_INPUT);
        table.setRowHeight(34);
        table.setGridColor(Theme.BORDER_COLOR);
        table.setSelectionBackground(new Color(60, 80, 120));
        table.setSelectionForeground(Theme.TEXT_PRIMARY);
        table.setShowVerticalLines(false);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setFillsViewportHeight(true);

        //alternating row colors
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable t, Object val, boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                setBackground(sel
                    ? t.getSelectionBackground()
                    : (row % 2 == 0 ? Theme.BG_PANEL : Theme.ROW_ALT));
                setForeground(Theme.TEXT_PRIMARY);
                setFont(Theme.FONT_INPUT);
                setBorder(new EmptyBorder(0, 10, 0, 10));
                setHorizontalAlignment(col == 1 ? LEFT : CENTER);
                return this;
            }
        });

        //header styling
        JTableHeader header = table.getTableHeader();
        header.setBackground(Theme.BG_INPUT);
        header.setForeground(Theme.TEXT_MUTED);
        header.setFont(Theme.FONT_BOLD);
        header.setBorder(new LineBorder(Theme.BORDER_COLOR, 1));
        ((DefaultTableCellRenderer) header.getDefaultRenderer())
            .setHorizontalAlignment(SwingConstants.CENTER);

        //column widths
        int[] widths = { 40, 260, 70, 80, 120 };
        for (int i = 0; i < widths.length; i++)
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
    }
}
