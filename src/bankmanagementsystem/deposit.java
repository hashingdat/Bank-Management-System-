package bankmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

public class deposit extends JFrame implements ActionListener {
    String pin;
    JTextField amount;
    JButton b1,b2;
    deposit(String pin) {
        this.pin = pin;
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(700, 700, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 700, 700);
        add(image);

        JLabel deposit = new JLabel("Enter Amount you want to Deposit");
        deposit.setBounds(150, 250, 250, 35);
        deposit.setFont(new Font("raleway", Font.BOLD, 14));
        deposit.setForeground(Color.white);
        image.add(deposit);

        amount = new JTextField();
        amount.setBounds(190, 300, 150, 25);
        image.add(amount);

        b1 = new JButton("Deposit");
        b1.setBounds(275, 375, 125, 25);
        b1.addActionListener(this);

        b2 = new JButton("back");
        b2.setBounds(275, 400, 125, 25);
        b2.addActionListener(this);
        image.add(b2);


        image.add(b1);


        setSize(700, 700);
        setLocation(350, 0);
        setVisible(true);}


        @Override
        public void actionPerformed (ActionEvent e){
            if (e.getSource() ==b1 ) {
                    String number = amount.getText();
                    Date date = new Date();

                    try{
                        conn c5  =new conn();
                        String query= "INSERT INTO BANK VALUES('"+pin+"','"+date+"','deposit ','"+number+"')";
                        c5.s.executeUpdate(query);
                        JOptionPane.showMessageDialog(null,"deposited successfully");

                        setVisible(false);
                        new transaction(pin).setVisible(true);

                    } catch (Exception ex) {
                        System.out.println(ex);
                    }




            }
            else if (e.getSource()==b2){
                setVisible(false);
                new transaction("").setVisible(true);

            }

        }

    public static void main(String[] args) {

        new deposit("");

    }
}

