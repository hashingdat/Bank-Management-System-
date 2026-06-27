package bankmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class withdrawl extends JFrame implements ActionListener {
    JTextField amount ;
    String pin;
    JButton b1,b2;
    withdrawl(String pin){
    this.pin = pin;

     setLayout(null);
     ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
     Image i2 = i1.getImage().getScaledInstance(700, 700, Image.SCALE_DEFAULT);
     ImageIcon i3 = new ImageIcon(i2);
     JLabel image = new JLabel(i3);
     image.setBounds(0, 0, 700, 700);
     add(image);


     JLabel withdraw = new JLabel("Enter Amount you want to withdraw");
     withdraw.setBounds(150, 250, 250, 35);
     withdraw.setFont(new Font("raleway", Font.BOLD, 14));
     withdraw.setForeground(Color.white);
     image.add(withdraw);

     amount = new JTextField();
     amount.setBounds(190, 300, 150, 25);
     image.add(amount);


     b1 = new JButton("withdraw");
     b1.setBounds(275, 375, 125, 25);
     b1.addActionListener(this);
     image.add(b1);

     b2 = new JButton("back");
     b2.setBounds(275, 400, 125, 25);
     b2.addActionListener(this);
     image.add(b2);


     image.add(b1);







     setSize(800,800);
     setLocation(300,0);
     setVisible(true);
 }


    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==b1 ){
            String num=amount.getText();
            Date date =new Date();
            int withdrawlamt=Integer.parseInt(num);
            try{
                conn c6 = new conn ();


                int balance = 0;
                ResultSet rs = c6.s.executeQuery(
                        "SELECT * FROM bank WHERE pinumber = '" + pin + "'"
                );

                while (rs.next()) {
                    String type =rs.getString("type");
                    int amt =Integer.parseInt(rs.getString("amount"));
                    if (type.equalsIgnoreCase("deposit " )){
                        balance +=amt ;
                    }
                    else {
                        balance -=amt;
                    }
                }


                if(balance>withdrawlamt) {
                    String query = "INSERT INTO bank VALUES('" + pin + "','" + date + "','withdrawl','" + num + "')";
                    c6.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null, "please collect your money ");
                    setVisible(false);
                    new transaction(pin).setVisible(true);
                }
                else{
                    JOptionPane.showMessageDialog(null,"insufficient balance");
                }

            }

            catch (Exception ex) {
                System.out.println(ex);
            }


        }
        if(e.getSource()==b2){
            setVisible(false);
            new transaction(pin).setVisible(true);

        }
    }

    public static void main(String[] args) {
        new withdrawl("");
    }
}



