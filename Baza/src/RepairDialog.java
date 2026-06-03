import javax.swing.*;
import java.awt.*;

public class RepairDialog extends JDialog {

    private JTextField sprzetField;
    private JTextField kosztField;

    public RepairDialog(MainWindow parent) {
        super(parent, "Nowe zgłoszenie", true);

        setSize(300, 200);
        setLocationRelativeTo(parent);
        setLayout(new GridLayout(3, 2));

        sprzetField = new JTextField();
        kosztField = new JTextField();

        JButton saveBtn = new JButton("Zatwierdź");

        add(new JLabel("Sprzęt:"));
        add(sprzetField);
        add(new JLabel("Koszt:"));
        add(kosztField);
        add(new JLabel());
        add(saveBtn);

        saveBtn.addActionListener(e -> {
            saveData(parent);
        });
    }

    private void saveData(MainWindow parent) {
        String sprzet = sprzetField.getText().trim();
        String kosztText = kosztField.getText().trim();

        if (sprzet.isEmpty() || kosztText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Uzupełnij wszystkie pola!");
            return;
        }

        double koszt;

        try {
            koszt = Double.parseDouble(kosztText);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Koszt musi być liczbą!");
            return;
        }

        DBHelper.insertZgloszenie(sprzet, koszt);

        parent.loadData(); // 🔥 odświeżenie tabeli
        dispose();
    }
}