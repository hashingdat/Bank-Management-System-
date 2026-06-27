package bankmanagementsystem;


import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;

public class minstatement extends JFrame {
    String pin;
    minstatement(String pin){

        this.pin=pin;
        setSize(700,700);
        setLocation(350,0);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(700,700,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,700,700);
        add(image);


        JLabel message=new JLabel("your ministatement is ");
        message.setBounds(150,250,250,35);
        message.setFont(new Font("raleway", Font.BOLD,20));
        message.setForeground(Color.white);
        image.add(message);

        try{
            conn c =new conn();
            String query= "select * from bank where pinumber ='"+pin+"'";
            ResultSet rs =c.s.executeQuery(query);
            int y=300;
            int i=5;
            while(rs.next()&&i>0){
                String type= rs.getString("type");
                int amount =Integer.parseInt(rs.getString("amount"));
                String date = rs.getString("date");

                if(date != null) {
                    String[] parts = date.split(" ");

                    if(parts.length >= 6) {
                        String shortDate = parts[2] + " " + parts[1] + " " + parts[5];
                        System.out.println(shortDate);
                    } else {
                        System.out.println(date);
                    }
                }


                JLabel types =new JLabel("Type:"+ type +"     Date:" + date+"     Amount: " + amount);
                types.setBounds(150,y,250,15);
                types.setFont(new Font("Raleway",Font.BOLD,10));
                types.setForeground(Color.white);
                image.add(types);
                y=y+20;
                i--;









            }





        } catch (Exception e) {
            throw new RuntimeException(e);
        }










        setVisible(true);

    }

    public static void main(String[] args) {
        new minstatement("");
    }
}
