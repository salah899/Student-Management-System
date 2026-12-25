import javax.swing.*;

public class EditStudentDialog extends JDialog {
    private JPanel contentPane;
    private JTextField idField;
    private JTextField nameField;
    private JTextField ageField;
    private JTextField emailField;
    private JTextField phoneField;
    private JButton saveButton;
    private JButton cancelButton;
    private Object[] data = null;

    public EditStudentDialog(JFrame parent, Object[] oldData) {
        super(parent, "Edit Student", true);
        setContentPane(contentPane);
        setSize(400, 300);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        idField.setText(String.valueOf(oldData[0]));
        nameField.setText(String.valueOf(oldData[1]));
        ageField.setText(String.valueOf(oldData[2]));
        emailField.setText(String.valueOf(oldData[3]));
        phoneField.setText(String.valueOf(oldData[4]));

        JTextField[] fields = {idField, nameField, ageField, emailField, phoneField};
        for (JTextField f : fields) {
            f.addActionListener(e -> saveButton.doClick());
        }

        saveButton.addActionListener(e -> {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String age = ageField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();

            if (id.isEmpty() || name.isEmpty() || age.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(contentPane, "Please fill all fields");
                return;
            }
            try {
                Integer.parseInt(id);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(contentPane, "id must be a number");
                return;
            }
            try {
                Integer.parseInt(age);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(contentPane, "Age must be a number");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(contentPane,
                    "Are you sure you want to save changes?",
                    "Confirm Edit", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                data = new Object[]{id, name, age, email, phone};
                dispose();
            }
        });

        cancelButton.addActionListener(e -> dispose());
    }

    public Object[] showDialog() {
        setVisible(true);
        return data;
    }
}
