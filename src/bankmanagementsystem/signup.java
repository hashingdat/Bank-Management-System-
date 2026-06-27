package bankmanagementsystem;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;
import java.awt.*;
import java.awt.event.*;


public class signup extends JFrame implements ActionListener{
    long random;
    JButton clear ,signup;
    JTextField nametxt,fnametxt,emailtxt,addtxt,citytxt,statetxt;
    JDateChooser date;
    JLabel formno,name,fname,dob,personaldetails,title,gender,email,marital,address_line,city,state;
    JRadioButton male,female,married,unmarried;
    ButtonGroup group,group1;



    signup(){
        setLayout(null);

        Random ran =new Random();
        random=Math.abs((ran.nextLong()%9000l)+1000l);
        formno=new JLabel("Application Form No"+random);
        formno.setBounds(100,10,500,35);
        formno.setFont(new Font("raleway",Font.BOLD,35));
        add(formno);


        title =new JLabel("page 1");
        title.setBounds(250,75,200,35);
        title.setFont(new Font("raleway",Font.BOLD,30));
        add(title);

        personaldetails =new JLabel("Personal Details");
        personaldetails.setBounds(200,125,300,35);
        personaldetails.setFont(new Font("raleway",Font.BOLD,30));
        add(personaldetails);

        name =new JLabel("1. Name:");
        name.setBounds(100,175,100,30);
        name.setFont(new Font("raleway",Font.BOLD,20));
        add(name);

        nametxt= new JTextField();
        nametxt.setBounds(300,175,300,25);
        add(nametxt);


        fname =new JLabel("2. Father's name:");
        fname.setBounds(100,225,250,25);
        fname.setFont(new Font("raleway",Font.BOLD,20));
        add(fname);

        fnametxt=new JTextField();
        fnametxt.setBounds(300,225,300,25);
        add(fnametxt);


        dob =new JLabel("3. Date of Birth:");
        dob.setBounds(100,275,250,25);
        dob.setFont(new Font("raleway",Font.BOLD,20));
        add(dob);

        date = new JDateChooser();
        date.setBounds(300,275,300,25);
        add(date);

        gender =new JLabel("4. Gender:");
        gender.setBounds(100,325,250,25);
        gender.setFont(new Font("raleway",Font.BOLD,20));
        add(gender);

        male = new JRadioButton("Male");
        male.setBounds(300,325,100,25);
        male.setBackground(Color.white);
        add (male);

        female = new JRadioButton("Female");
        female.setBounds(400,325,100,25);
        female.setBackground(Color.white);
        add (female);

        group= new ButtonGroup();
        group.add(male);
        group.add(female);


        email =new JLabel("5. Email Address:");
        email.setBounds(100,375,250,25);
        email.setFont(new Font("raleway",Font.BOLD,20));
        add(email);

        emailtxt=new JTextField();
        emailtxt.setBounds(300,375,300,25);
        add(emailtxt);


        marital =new JLabel("6. Marital Status:");
        marital.setBounds(100,425,250,25);
        marital.setFont(new Font("raleway",Font.BOLD,20));
        add(marital);

        married = new JRadioButton("Married");
        married.setBounds(300,425,100,25);
        married.setBackground(Color.white);
        add (married);

        unmarried = new JRadioButton("Unmarried");
        unmarried.setBounds(400,425,100,25);
        unmarried.setBackground(Color.white);
        add (unmarried);


        group1= new ButtonGroup();
        group1.add(married);
        group1.add(unmarried);


        address_line =new JLabel("7. address:");
        address_line.setBounds(100,475,250,25);
        address_line.setFont(new Font("raleway",Font.BOLD,20));
        add(address_line);

        addtxt=new JTextField();
        addtxt.setBounds(300,475,300,25);
        add(addtxt);


        city =new JLabel("8. city:");
        city.setBounds(100,525,250,25);
        city.setFont(new Font("raleway",Font.BOLD,20));
        add(city);

        citytxt=new JTextField();
        citytxt.setBounds(300,525,300,25);
        add(citytxt);

        state =new JLabel("9. state");
        state.setBounds(100,575,250,25);
        state.setFont(new Font("raleway",Font.BOLD,20));
        add(state);

        statetxt=new JTextField();
        statetxt.setBounds(300,575,300,25);
        add(statetxt);

        signup=new JButton("Next");
        signup.setBounds(200,610,300,30);
        signup.addActionListener(this);
        add(signup);


        getContentPane().setBackground(Color.white);
        setSize(700,700);
        setLocation(350,0);
        setVisible(true);




    }


        @Override
        public void actionPerformed(ActionEvent e) {
        String formno=""+random;
        String name =nametxt.getText();
        String fname=fnametxt.getText();
        String dob= ((JTextField )date.getDateEditor().getUiComponent()).getText();
        String gender=null;
        if(male.isSelected()){
            gender="male";

        }
        else if(female.isSelected()){
            gender="female";
        }

        String email=emailtxt.getText();
        String marital_status=null;
            if(married.isSelected()){
                marital_status="married";

            }
            else if(unmarried.isSelected()){
                marital_status="unmarried";
            }
            String address=addtxt.getText();
            String city=citytxt.getText();
            String state=statetxt.getText();

            try {

                if(name.equals("")){
                    JOptionPane.showMessageDialog(null,"Name is required");
                }

//                else if(fname.equals("")){
//                    JOptionPane.showMessageDialog(null,"Father's name is required");
//                }
//
//                else if(email.equals("")){
//                    JOptionPane.showMessageDialog(null,"Email is required");
//                }
//
//                else if(gender == null){
//                    JOptionPane.showMessageDialog(null,"Gender is required");
//                }

                else {

                    conn c = new conn();
//                                              signup(form_no, name,fname,dob ,gender ,emailaddress ,marital_status ),,city varchar(50),state varchar(50));
                    String query = "INSERT INTO signup(form_no,name,fname,dob,gender,emailaddress,marital_status,address,city,state) VALUES('"
                            +formno+"','"
                            +name+"','"
                            +fname+"','"
                            +dob+"','"
                            +gender+"','"
                            +email+"','"
                            +marital_status+"','"
                            +address+"','"
                            +city+"','"
                            +state+"')";
                    c.s.executeUpdate(query);

                    JOptionPane.showMessageDialog(null,"Data Inserted Successfully");
                    setVisible(false);
                    new signuptwo(formno).setVisible(true);
                }

            }
            catch(Exception e1){

                e1.printStackTrace();

            }



        }



    public static void main(String[] args) {

        new signup();
    }
}



