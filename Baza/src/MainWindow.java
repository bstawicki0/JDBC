import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainWindow extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public MainWindow() {
        setTitle("System Rejestracji Usterki");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        model = new DefaultTableModel(new Object[]{"ID", "Sprzęt", "Koszt naprawy"}, 0);
        table = new JTable(model);

        JButton addBtn = new JButton("Dodaj nowe zgłoszenie");

        addBtn.addActionListener(e -> {
            RepairDialog dialog = new RepairDialog(this);
            dialog.setVisible(true);
        });

        setLayout(new BorderLayout());
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(addBtn, BorderLayout.SOUTH);

        loadData();
    }

    public void loadData() {
        model.setRowCount(0);

        for (Object[] row : DBHelper.getAllZgloszenia()) {
            model.addRow(row);
        }
    }
}