package bankmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class transaction extends JFrame implements ActionListener {
    String pin;
    JButton b1,b2,b3,b4,b5,b6,b7;
    transaction(String pin){
        this.pin=pin;

        setLayout(null);

        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2= i1.getImage().getScaledInstance(700,700, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,700,700);
        add(image);
        setVisible(true);

        b1=new JButton("Deposit");
        b1.setBounds(125,325,125,25);
        b1.addActionListener(this);
        image.add(b1);

         b2=new JButton(" Withdrawl");
        b2.setBounds(275,325,125,25);
        b2.addActionListener(this);
        image.add(b2);

        b3=new JButton("mini-Statement");
        b3.setBounds(125,350,125,25);
        b3.addActionListener(this);
        image.add(b3);

        b4=new JButton("Check Balance ");
        b4.setBounds(275,350,125,25);
        b4.addActionListener(this);
        image.add(b4);

        b5=new JButton("PIN change");
        b5.setBounds(125,375,125,20);
        b5.addActionListener(this);
        image.add(b5);

        b6=new JButton("Fast Cash");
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

        new transaction("");
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1)
          {
              setVisible(false);
              new deposit(pin).setVisible(true);

          }

        if(e.getSource()==b2)
          {
              setVisible(false);
              new withdrawl(pin).setVisible(true);


          }
        if(e.getSource()==b3)
        {


        }
        if(e.getSource()==b4)
        {
            setVisible(false);
            new balance(pin).setVisible(true);


        }
        if(e.getSource()==b5)
        {
            setVisible(false);
            new change(pin).setVisible(true);

        }

        if(e.getSource()==b6)
        {
            setVisible(false);
            new fastcash(pin).setVisible(true);

        }

        if(e.getSource()==b7)
        {
            System.exit(0);

        }

    }
}
