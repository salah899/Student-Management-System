import javax.swing.*;
import java.awt.*;

public class Layoutsection {
    public static void main(String[] args){
        JFrame frame = new JFrame();
        frame.setTitle("calculator");
        frame.setSize(500,600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //frame.setLayout(new FlowLayout(FlowLayout.LEFT));
        String nums[]={"1","2","3","/","4","5","6","-","7","8","9","*","c","0","=","+"};
        JPanel itemPanel= new JPanel(new GridLayout(4,4,10,10));
        JTextField text=new JTextField();
        text.setPreferredSize(new Dimension(50,50));
        for (String num:nums){
             JButton btn=new JButton(num);
             itemPanel.add(btn);
        }

        frame.add(text,BorderLayout.NORTH);
        frame.add(itemPanel,BorderLayout.CENTER);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

