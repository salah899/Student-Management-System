import javax.swing.*;

public class AddStudentDialog extends JDialog {
    private JPanel contentPane;
    private JTextField idField;
    private JTextField nameField;
    private JTextField ageField;
    private JTextField emailField;
    private JTextField phoneField;
    private JButton saveButton;
    private JButton cancelButton;

    private Object[] data = null; // لو فضلت null يبقى المستخدم عمل Cancel

    public AddStudentDialog(JFrame parent) {
        super(parent, "Add Student", true); // true = modal
        setContentPane(contentPane);
        getRootPane().setDefaultButton(saveButton);
        setSize(400, 300);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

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
                Integer.parseInt(age);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(contentPane, "Age must be a number");
                return;
            }
            data = new Object[]{id, name, age, email, phone};
            dispose();
        });

        cancelButton.addActionListener(e -> dispose());
    }

    public Object[] showDialog() {
        setVisible(true);
        return data;
    }
}
