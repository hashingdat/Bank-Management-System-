package bankmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class balance extends JFrame implements ActionListener {
    String pin;
    JButton b2;
    balance(String pin) {

        this.pin =pin;
        setLayout(null);
        setSize(700, 700);
        setLocation(350,0);


        ImageIcon i1 =new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 =i1.getImage().getScaledInstance(700,700,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image =new JLabel(i3);
        image.setBounds(0,0,700,700);
        add(image);

        JLabel message=new JLabel("your current balance is :");
        message.setBounds(150,250,250,35);
        message.setForeground(Color.white);
        image.add(message);

        b2 = new JButton("back");
        b2.setBounds(275, 400, 125, 25);
        b2.addActionListener(this);
        image.add(b2);
        try{
            conn c =new conn();
            int balance =0;
            String query="select * from bank where pinumber ='"+pin+"'";
            ResultSet rs=c.s.executeQuery(query);

            while (rs.next()){
                String type=rs.getString("type");
                int amount =Integer.parseInt(rs.getString("amount"));
                if(type.equalsIgnoreCase("deposit "))
                {
                    balance=balance+amount;
                }
                else{
                    balance =balance-amount;
                }


            }

            JLabel bal  =new JLabel("Rs" + balance);
            bal.setBounds(300,250,250,35);
            bal.setFont(new Font("Raleway",Font.BOLD,16));
            bal.setForeground(Color.white);
            image.add(bal);


        } catch (Exception e) {
            throw new RuntimeException(e);
        }



        setVisible(true);

    }

    public static void main(String[] args) {
        new balance("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
        new transaction(pin).setVisible(true);

    }
}
