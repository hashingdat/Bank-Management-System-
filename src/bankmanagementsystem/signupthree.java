package bankmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class signupthree extends JFrame implements ActionListener {
    String no;
    JLabel title,accounttype,cardno,card,Pin,Pinno,Services;
    JRadioButton saving,current,fixed ,recurring;
    JCheckBox c1,c2,c3,c4,c5,c6,c7;
    JButton Submit,Cancel;
    signupthree(String no){
        this.no=no;

        setLayout(null);


        title =new JLabel("PAGE 3: Additional Details");
        title.setBounds(200,10,500,35);
        title.setFont(new Font("raleway",Font.BOLD,30));
        add(title);


        accounttype =new JLabel("Account Type");
        accounttype.setBounds(50,100,200,35);
        accounttype.setFont(new Font("raleway",Font.BOLD,30));
        add(accounttype);

        saving =new JRadioButton("Saving Account");
        saving.setBounds(50,150,200,25);
        saving.setBackground(Color.white);
        saving.setFont(new Font("raleway",Font.BOLD,20));
        add(saving);

        current=new JRadioButton("Current Account");
        current.setBounds(50,180,250,25);
        current.setBackground(Color.white);
        current.setFont(new Font("raleway",Font.BOLD,20));
        add(current);

        fixed =new JRadioButton("Fixed Deposit Account");
        fixed.setBounds(350,150,400,25);
        fixed.setBackground(Color.white);
        fixed.setFont(new Font("raleway",Font.BOLD,20));
        add(fixed);


        recurring =new JRadioButton("Reccuring Deposit Account");
        recurring.setBounds(350,180,400,25);
        recurring.setBackground(Color.white);
        recurring.setFont(new Font("raleway",Font.BOLD,20));
        add(recurring);

        ButtonGroup group=new ButtonGroup();
        group.add(saving);
        group.add(current);
        group.add(fixed);
        group.add(recurring);

        card =new JLabel("Card No");
        card.setBounds(50,250,200,35);
        card.setFont(new Font("raleway",Font.BOLD,30));
        add(card);

        cardno =new JLabel("XXXX-XXXX-XXXX-0621");
        cardno.setBounds(200,250,400,35);
        cardno.setFont(new Font("raleway",Font.BOLD,30));
        add(cardno);

        Pin =new JLabel(" PIN");
        Pin.setBounds(50,300,200,35);
        Pin.setFont(new Font("raleway",Font.BOLD,30));
        add(Pin);

        Pinno =new JLabel("XXXX");
        Pinno.setBounds(200,300,400,35);
        Pinno.setFont(new Font("raleway",Font.BOLD,30));
        add(Pinno);


        Services =new JLabel("Services Required");
        Services.setBounds(50,350,300,35);
        Services.setFont(new Font("raleway",Font.BOLD,25));
        add( Services);

        c1 =new JCheckBox("ATM");
        c1.setBounds(50,400,200,25);
        c1.setBackground(Color.white);
        c1.setFont(new Font("raleway",Font.BOLD,20));
        add( c1);

        c2 =new JCheckBox("Mobile Banking");
        c2.setBounds(50,450,200,25);
        c2.setBackground(Color.white);
        c2.setFont(new Font("raleway",Font.BOLD,20));
        add( c2);

        c3 =new JCheckBox("Checkbook");
        c3.setBackground(Color.white);
        c3.setBounds(50,500,200,25);
        c3.setFont(new Font("raleway",Font.BOLD,20));
        add( c3);

        c4 =new JCheckBox("E-Statement");
        c4.setBackground(Color.white);
        c4.setBounds(250,400,200,25);
        c4.setFont(new Font("raleway",Font.BOLD,20));
        add( c4);

        c5 =new JCheckBox("Email and SMS alert");
        c5.setBackground(Color.white);
        c5.setBounds(250,450,200,25);
        c5.setFont(new Font("raleway",Font.BOLD,20));
        add( c5);

        c6 =new JCheckBox("Internet banking");
        c6.setBackground(Color.white);
        c6.setBounds(250,500,200,25);
        c6.setFont(new Font("raleway",Font.BOLD,20));
        add( c6);

        c7 =new JCheckBox("I hearby declare that the above enterd details are correct");
        c7.setBackground(Color.white);
        c7.setBounds(50,550,600,25);
        c7.setFont(new Font("raleway",Font.BOLD,15));
        add( c7);

        Submit =new JButton("Submit");
        Submit.setBounds(50,600,200,35);
        Submit.setFont(new Font("raleway",Font.BOLD,30));
        Submit.addActionListener(this);
        add(Submit);



        Cancel =new JButton("Cancel");
        Cancel.setBounds(250,600,200,35);
        Cancel.setFont(new Font("raleway",Font.BOLD,30));
        add(Cancel);





        getContentPane().setBackground(Color.white);
        setSize(700, 700);
        setLocation(350, 0);
        setVisible(true);


        }
    public static void main(String[] args) {
        new signupthree("");


    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==Submit) {
            String formno = no;
            String Saccount = null;
            if (saving.isSelected()) {
                Saccount = "Savings Account";

            } else if (current.isSelected()) {
                Saccount = "Current Account";
            } else if (fixed.isSelected()) {
                Saccount = "FixedDeposit Account";
            } else if (recurring.isSelected()) {
                Saccount = "ReccuringDeposit Account";
            }

            Random ran1 = new Random();
            long suffix=ran1.nextLong(100000000L);
            long cardnum= 6306000000000000L+suffix;
            String cardno=""+cardnum;


            Random ran2 = new Random();
            String pinno = "" + Math.abs(ran2.nextInt(9000) + 1000);

            String facility = "";
            if (c1.isSelected()) {
                facility = facility + "ATM card ";
            }  if (c2.isSelected()) {
                facility = facility + "Mobile Banking";
            }  if (c3.isSelected()) {
                facility = facility + "Checkbook,";
            }  if (c4.isSelected()) {
                facility = facility + "E-Statement";
            }  if (c5.isSelected()) {
                facility = facility + "Email and SMS alert";
            }  if (c6.isSelected()) {
                facility = facility + "Internet banking";
            }

            try {
                conn c3 = new conn();
                String query1 = "Insert into signupthree values" +
                        "('" + formno + "','" + Saccount + "','" + facility + "','" + cardno + "','" + pinno + "') ";
                String query2 = "Insert into login values" +
                        "('" + formno + "','" + cardno + "','" + pinno + "') ";
                c3.s.executeUpdate(query1);
                c3.s.executeUpdate(query2);
                JOptionPane.showMessageDialog(null,"card number:"+cardno +  " \n pin:" +pinno);

                setVisible(false);
                new login().setVisible(true);




            } catch (Exception e3) {
                System.out.println(e3);
            }

        }













    }
}
