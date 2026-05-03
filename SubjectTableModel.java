import javax.swing.table.DefaultTableModel;
import java.util.List;

public class SubjectTableModel extends DefaultTableModel {

    private static final String[] COLUMNS = {
        "#", "Subject Name", "Units", "Grade", "Weighted Grade"
    };

    public SubjectTableModel() {
        super(COLUMNS, 0);
    }

    @Override
    public boolean isCellEditable(int row, int col) {
        return false;
    }

    //append a single subject row.
    public void addSubject(int number, Subject s) {
        addRow(new Object[]{
            number,
            s.getName(),
            String.format("%.0f", s.getUnits()),
            String.format("%.2f", s.getGrade()),
            String.format("%.2f", s.getWeightedGrade())
        });
    }

    //clear and reload all rows from the given list.
    public void reload(List<Subject> subjects) {
        setRowCount(0);
        for (int i = 0; i < subjects.size(); i++)
            addSubject(i + 1, subjects.get(i));
    }

    //renumber the column after a removal.
    public void renumber() {
        for (int i = 0; i < getRowCount(); i++)
            setValueAt(i + 1, i, 0);
    }
}
