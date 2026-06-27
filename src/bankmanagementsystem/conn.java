package bankmanagementsystem;

import java.sql.*;


public class conn {
    Connection c;
    Statement s;
    conn(){
        System.out.println("connected");
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bankmanagementsystem",
                    "root",
                    "BR06BP5000"
            );
            s=c.createStatement();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}


