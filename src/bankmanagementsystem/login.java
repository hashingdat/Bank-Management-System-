package bankmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.sql.SQLException;

public class login extends JFrame implements ActionListener {

    JButton signin,signup,clear;
    JTextField cardtext;
    JPasswordField pintext;
    login(){
        setSize(700,700);
        setLocation(350,0);
        getContentPane().setBackground(Color.white);
        setLayout(null);
        setTitle("Automated teller machine ");
        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
        Image i2= i1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel label=new JLabel(i3);
        label.setBounds(50,50,100,100);
        add(label);


        JLabel textfield=new JLabel("WELCOME TO ATM ");
        textfield.setFont(new Font("osward",Font.BOLD,30));
        textfield.setBounds(200,75,400,40);
        add(textfield);


    JLabel cardno=new JLabel("Card No: ");
        cardno.setFont(new  Font("raleway",Font.BOLD,22));
        cardno.setBounds(200,150,150,30);
        add(cardno);

        cardtext=new JTextField();
        cardtext.setBounds(300,150,150,30);
        add(cardtext);


        JLabel pinno=new JLabel("PIN: ");
        pinno.setFont(new  Font("raleway",Font.BOLD,22));
        pinno.setBounds(200,220,150,30);
        add(pinno);

       pintext=new JPasswordField();
       pintext.setBounds(300,220,150,30);
       add(pintext);


       signin = new JButton("sign in");
       signin.setBounds(200,300,125,30);
       signin.addActionListener(this);
       add(signin);

        clear = new JButton("clear");
        clear.setBounds(330,300,125,30);
        clear.addActionListener(this);
        add(clear);

        signup = new JButton("signup");
        signup.setBounds(200,350,250,30);
        signup.addActionListener(this);
        add(signup);

        setVisible(true);
}

public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==clear){
            cardtext.setText("");
            pintext.setText("");

        }
        else if (ae.getSource()==signup){
            setVisible(false);
            new signup();

        }
        else if (ae.getSource()==signin){
            conn c4=new conn();
            String cardno=cardtext.getText();
            String pin =pintext.getText();
            String query = "select * from login where cardnumber='" +
                    cardno + "' and pin='" + pin + "'";
            try {
               ResultSet rs= c4.s.executeQuery(query);

               if(rs.next()){
                   setVisible(false);
                   new transaction(pin).setVisible(true);
               }
               else{
                   JOptionPane.showMessageDialog(null,"invalid credentials");
               }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }


        }


}

    public static void main(String[] args) {

        new login();
    }
}


