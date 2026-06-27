package bankmanagementsystem;
import bankmanagementsystem.conn;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;
import java.awt.*;
import java.awt.event.*;


public class signuptwo extends JFrame implements ActionListener  {
    String formno;
    JButton  signup;
    JTextField aadhartxt, pantxt, Occupationaltxt, Incometxt, educationaltxt;
    JLabel title;
    JLabel AdditionalDetails;
    JLabel religion;
    JLabel category;
    JLabel Income;
    JLabel educational;
    JLabel occupation;
    JLabel pan;
    JLabel aadhar;
    JLabel citizen;
    JComboBox religions,cate;
    JRadioButton juniorcitizen, seniorcitizen;
    ButtonGroup group1;


    signuptwo(String formno) {
        this.formno=formno;
        setLayout(null);





        title = new JLabel("page 2");
        title.setBounds(250, 75, 200, 35);
        title.setFont(new Font("raleway", Font.BOLD, 30));
        add(title);


        AdditionalDetails = new JLabel("Personal Details");
        AdditionalDetails.setBounds(200, 125, 300, 35);
        AdditionalDetails.setFont(new Font("raleway", Font.BOLD, 30));
        add(AdditionalDetails);


        religion = new JLabel("1. Religion");
        religion.setBounds(100, 175, 200, 35);
        religion.setFont(new Font("raleway", Font.BOLD, 30));
        add(religion);

        String religion[] = {"Hindu", "Muslim", "Sikh", "Christian"};
        religions = new JComboBox(religion);
        religions.setBounds(350, 175, 300, 30);
        add(religions);


        category = new JLabel("2. Category:");
        category.setBounds(100, 225, 200, 35);
        category.setFont(new Font("raleway", Font.BOLD, 30));
        add(category);

        String cat[] = {"GEN", "OBC", "SC", "ST"};
        cate = new JComboBox(cat);
        cate.setBounds(350, 225, 300, 30);
        add(cate);


        Income = new JLabel("3. Income:");
        Income.setBounds(100, 275, 250, 35);
        Income.setFont(new Font("raleway", Font.BOLD, 30));
        add(Income);

        Incometxt = new JTextField();
        Incometxt.setBounds(350, 275, 300, 30);
        add(Incometxt);


        educational = new JLabel("4. Education:");
        educational.setBounds(100, 325, 250, 35);
        educational.setFont(new Font("raleway", Font.BOLD, 30));
        add(educational);

        educationaltxt = new JTextField();
        educationaltxt.setBounds(350, 325, 300, 30);
        add(educationaltxt);


        citizen = new JLabel("5. senior citizen");
        citizen.setBounds(100, 375, 250, 35);
        citizen.setFont(new Font("raleway", Font.BOLD, 30));
        add(citizen);

        seniorcitizen = new JRadioButton("Yes");
        seniorcitizen.setBounds(350, 375, 100, 25);
        seniorcitizen.setBackground(Color.white);
        add(seniorcitizen);

        juniorcitizen = new JRadioButton("no");
        juniorcitizen.setBounds(450, 375, 100, 25);
        juniorcitizen.setBackground(Color.white);
        add(juniorcitizen);

        group1 = new ButtonGroup();
        group1.add(seniorcitizen);
        group1.add(juniorcitizen);





        occupation = new JLabel("6. Occupation:");
        occupation.setBounds(100, 425, 300, 35);
        occupation.setFont(new Font("raleway", Font.BOLD, 30));
        add(occupation);

        Occupationaltxt = new JTextField();
        Occupationaltxt.setBounds(350, 425, 300, 30);
        add(Occupationaltxt);


        pan = new JLabel("7. PAN No:");
        pan.setBounds(100, 475, 250, 35);
        pan.setFont(new Font("raleway", Font.BOLD, 30));
        add(pan);

        pantxt = new JTextField();
        pantxt.setBounds(350, 475, 300, 30);
        add(pantxt);


        aadhar = new JLabel("8. Aadhar No:");
        aadhar.setBounds(100, 525, 250, 35);
        aadhar.setFont(new Font("raleway", Font.BOLD, 30));
        add(aadhar);

        aadhartxt = new JTextField();
        aadhartxt.setBounds(350, 525, 300, 30);
        add(aadhartxt);


        signup = new JButton("Next");
        signup.setBounds(200, 600, 300, 30);
        signup.addActionListener(this);
        add(signup);


        getContentPane().setBackground(Color.white);
        setSize(700, 700);
        setLocation(350, 0);
        setVisible(true);




    }
    @Override
    public void actionPerformed( ActionEvent e1){

        String form=formno;
        String sreligion=(String) religions.getSelectedItem();
        String scategory=(String) cate.getSelectedItem();
        String sIncome =Incometxt.getText();
        String sQualification=educationaltxt.getText();
        String scitizenship=null;
        if(seniorcitizen.isSelected()){
            scitizenship="Senior citizen";

        }
        else if(juniorcitizen.isSelected()){
            scitizenship="";
        }
        String soccupation =Occupationaltxt.getText();
        String sPan=pantxt.getText();
        String saadhar =aadhartxt.getText();


        try {


                conn c2 = new conn();

                String query = "INSERT INTO Signuptwo(form_no ,religion,category,Income,Qualification,citizen,Occupation,Aadharno,PANno) VALUES('"
                        +form+"','"
                        +sreligion+"','"
                        +scategory+"','"
                        +sIncome+"','"
                        +sQualification+"','"
                        +scitizenship+"','"
                        +soccupation+"','"
                        +saadhar+"','"
                        +sPan+"')";
                c2.s.executeUpdate(query);

            setVisible(false);
            new signupthree(formno);


            }


        catch(Exception e2){

            e2.printStackTrace();

        }


    }





    public static void main(String[] args) {
        new signuptwo("");
    }
}


