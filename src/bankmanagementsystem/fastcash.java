package bankmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;




public class fastcash extends JFrame implements ActionListener {
    String pin,amount;
    JButton b1,b2,b3,b4,b5,b6,b7;
    fastcash(String pin){
        this.pin=pin;

        setLayout(null);

        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2= i1.getImage().getScaledInstance(700,700, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,700,700);
        add(image);
        setVisible(true);

        b1=new JButton("Rs 100");
        b1.setBounds(125,325,125,25);
        b1.addActionListener(this);
        image.add(b1);

        b2=new JButton("Rs 200");
        b2.setBounds(275,325,125,25);
        b2.addActionListener(this);
        image.add(b2);

        b3=new JButton("Rs 500");
        b3.setBounds(125,350,125,25);
        b3.addActionListener(this);
        image.add(b3);

        b4=new JButton("Rs 1000");
        b4.setBounds(275,350,125,25);
        b4.addActionListener(this);
        image.add(b4);

        b5=new JButton("Rs 5000");
        b5.setBounds(125,375,125,20);
        b5.addActionListener(this);
        image.add(b5);

        b6=new JButton("Rs 10000");
        b6.setBounds(275,375,125,25);
        b6.addActionListener(this);
        image.add(b6);

        b7=new JButton("Exit");
        b7.setBounds(275,400,125,25);
        b7.addActionListener(this);
        image.add(b7);
        setSize(700,700);
        setLocation(350,0);
        setVisible(true);



    }

    public static void main(String[] args) {
        new fastcash("");

    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b7) {
            setVisible(false);
            new transaction(pin).setVisible(true);

        } else {
            amount = ((JButton) e.getSource()).getText().substring(3);


            try {
                conn c = new conn();
//                ResultSet rs = c.s.executeQuery("select * FROM bank where pin = '" + pin + "'");
                ResultSet rs = c.s.executeQuery(
                        "SELECT * FROM bank WHERE pinumber = '" + pin + "'"
                );


                int balance = 0;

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






                if (Integer.parseInt(amount) > balance) {
                        JOptionPane.showMessageDialog(null, "Insuffcient balance ");
                    }
                else
                {
                        Date date = new Date();
                        String query = "INSERT INTO bank VALUES('" + pin + "','" + date + "','withdrawal','" + amount + "')";
                        c.s.executeUpdate(query);
                        JOptionPane.showMessageDialog(null,"debited succesfully");

                    }



            } catch (Exception ex) {
                System.out.println(ex);
            }


        }
    }
}