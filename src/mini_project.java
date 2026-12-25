import javax.swing.*;
import java.awt.*;

public class mini_project {
    public static void main(String[] args){
        JFrame frame = new JFrame();
        frame.setSize(new Dimension(700,900));
        //-----------------------------------------
        JPanel header=new JPanel();
        JLabel title=new JLabel("Coffee Shop");
        JButton btn1 =new JButton("All");
        JButton btn2 =new JButton("Hot");
        JButton btn3 =new JButton("Cold");
        JButton btn4 =new JButton("Desserts");
        frame.add(header,BorderLayout.NORTH);
        header.add(title);
        title.setForeground(Color.white);
        title.setFont(new Font("Arial",Font.BOLD,25));
        header.setLayout(new FlowLayout(FlowLayout.LEFT));
        header.add(Box.createHorizontalStrut(10));
        header.add(btn1);
        header.add(Box.createHorizontalStrut(2));
        header.add(btn2);
        header.add(Box.createHorizontalStrut(2));
        header.add(btn3);
        header.add(Box.createHorizontalStrut(2));
        header.add(btn4);
        header.setBackground(new Color(58,36,21));
        //-----------------------------------------
        frame.getContentPane().setBackground(new Color(247,240,231));
        //-----------------------------------------
        JPanel center=new JPanel(new GridLayout(3,3,10,10));
        frame.add(center);
        center.setBackground(new Color(247,240,231));
        String[] drinks={"Espresso (35 EGP)","Latte (55 EGP)"
                ,"Cappuccino (50 EGP)","Mocha (60 EGP)"
                ,"Iced Coffee (45 EGP)","Hot Chocolate (40 EGP)"
                ,"Tea (20 EGP)","Cheesecake (65 EGP)"
                ,"Croissnat (30 EGP)"};

        for (String drink : drinks){
            JButton btnd =new JButton(drink);
            btnd.setBackground(Color.WHITE);
            center.add(btnd);
        }
        //-----------------------------------------

        JPanel order=new JPanel();
        JTextArea reset =new JTextArea("Your Order");
        order.setPreferredSize(new Dimension(200,500));
        order.setBackground(new Color(247,240,231));
        reset.setPreferredSize(new Dimension(180,500));
        frame.add(order,BorderLayout.EAST);
        order.add(reset);
        //-----------------------------------------
        JPanel footer =new JPanel();
        footer.setBackground(new Color(247,240,231));
        frame.add(footer,BorderLayout.SOUTH);
        JButton clear=new JButton("Clear");
        JButton pay=new JButton("Pay");
        pay.setBackground(new Color(0x159C10));
        pay.setForeground(Color.WHITE);
        footer.setLayout(new FlowLayout(FlowLayout.RIGHT));
        footer.add(clear);
        footer.add(pay);
        //------------------------------------------
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
