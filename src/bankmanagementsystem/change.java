package bankmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class change extends JFrame implements ActionListener {
    JButton but1,but2;
    JLabel npin,rpin;
    JTextField j1,j2;
    String pin,newpin,reenterpin;

    change(String pin){
        this.pin=pin;
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(700,700,Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image =new JLabel(i3);
        image.setBounds(0,0,700,700);
        add(image);

        npin=new JLabel("Enter new PIN:");
        npin.setBounds(130,250,200,20);
        npin.setForeground(Color.white);
        npin.setFont(new Font("raleway", Font.BOLD,15));
        image.add(npin);

        j1=new JTextField();
        j1.setBounds(275,250,125,20);
        image.add(j1);

        rpin=new JLabel("Re-enter new PIN:");
        rpin.setBounds(130,300,200,30);
        rpin.setForeground(Color.white);
        rpin.setFont(new Font("raleway", Font.BOLD,15));
        image.add(rpin);

        j2=new JTextField();
        j2.setBounds(275,301,125,20);
        image.add(j2);

        but1=new JButton("Change");
        but1.setBounds(275,350,125,20);
        but1.addActionListener(this);
        image.add(but1);

        but2=new JButton("Cancel");
        but2.setBounds(275,375,125,20);
        but2.addActionListener(this);
        image.add(but2);






        setSize(700, 700);
        setLocation(350,0);
        setVisible(true);

    }

    public static void main(String[] args) {
        new change("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==but1){
            newpin=j1.getText();
            reenterpin=j2.getText();
            try {

                if (newpin.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please Enter new PIN");
                    return;

                }
                else if (reenterpin.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please Re-enter new PIN");
                    return;
                }

                else if (!newpin.equals(reenterpin)) {
                    JOptionPane.showMessageDialog(null, "Invalid match");
                    return;
                }
                else {

                    conn c = new conn();
                    String Query1 = "update bank set pinumber= '" + newpin + "'where pinumber = '" + pin + "'";
                    String Query2 = "update login set pin= '" + newpin + "'where pin = '" + pin + "'";
                    String Query3 = "update signupthree set pinnumber = '" + newpin + "'where pinnumber = '" + pin + "'";
                    c.s.executeUpdate(Query1);
                    c.s.executeUpdate(Query2);
                    c.s.executeUpdate(Query3);

                    JOptionPane.showMessageDialog(null, "PIN changed successfully");
                    setVisible(false);
                    new transaction(newpin).setVisible(true);
                }
            } catch (Exception ex) {
                System.out.println(ex);
            }


        }
        else{
            setVisible(false);
            new transaction(pin).setVisible(true);
        }

    }
}
