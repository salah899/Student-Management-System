import javax.swing.*;
import javax.swing.table.DefaultTableModel;
//import java.awt.*;
public class Student_Panel extends JFrame {
    private JPanel mainPanel;
    private JPanel header;
    private JPanel footer;
    private JButton ADD;
    private JButton editButton;
    private JButton deleteButton;
    private JTable StudentTable;
    public Student_Panel(){
        String[] columsname={"ID","name","age","Email","Phone"};
        setTitle("Student Registration");
        setSize(800,600);
        setContentPane(mainPanel);
        DefaultTableModel mod =new DefaultTableModel(columsname,0){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // التعديل يكون من الـ Edit بس
            }
        };
        StudentTable.setModel(mod);
        StudentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        mod.addRow(new Object[]{"1","salah","20","slh8993901@gmail.com","01019879737"});

        // ===== ADD =====
        ADD.addActionListener(e -> {
            AddStudentDialog dialog = new AddStudentDialog(this);
            Object[] newRow = dialog.showDialog();
            if (newRow != null) {
                mod.addRow(newRow);
            }
        });

        // ===== EDIT =====
        editButton.addActionListener(e -> {
            int row = StudentTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(mainPanel, "Please select a student first");
                return;
            }
            Object[] oldData = new Object[mod.getColumnCount()];
            for (int i = 0; i < mod.getColumnCount(); i++) {
                oldData[i] = mod.getValueAt(row, i);
            }
            EditStudentDialog dialog = new EditStudentDialog(this, oldData);
            Object[] newData = dialog.showDialog();
            if (newData != null) {
                for (int i = 0; i < newData.length; i++) {
                    mod.setValueAt(newData[i], row, i);
                }
            }
        });

        // ===== DELETE =====
        deleteButton.addActionListener(e -> {
            int row = StudentTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(mainPanel, "Please select a student first");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(mainPanel,
                    "Are you sure you want to delete " + mod.getValueAt(row, 1) + "?",
                    "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (confirm == JOptionPane.YES_OPTION) {
                mod.removeRow(row);
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
