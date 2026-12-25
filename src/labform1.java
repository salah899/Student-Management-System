import javax.swing.*;
import java.awt.*;

public class labform1 extends JFrame {
    private JPanel mainpanel;
    private JTextField textField1;
    private JPasswordField passwordField1;
    private JButton loginButton;
    private JButton exitButton;

    public labform1(){
        setSize(new Dimension(400,300));
        setTitle("student management system");
        add(mainpanel);
        setVisible(true);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        loginButton.addActionListener(e ->{
            String userName = textField1.getText();
            String Password = passwordField1.getText();
            if (userName.equals("admin") && Password.equals("admin")){
                //JOptionPane.showMessageDialog(mainpanel,"Success");
                new Student_Panel();
                this.dispose();
            }
            else{
                JOptionPane.showMessageDialog(mainpanel,"Wrong Username OR Password");
            }
        });
        exitButton.addActionListener(e  ->System.exit(0));

    }
}
