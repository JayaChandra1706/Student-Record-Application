package org.example;

import java.sql.*;
public class Conn {
    Connection c;
    Statement s;

    public Conn(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            c=DriverManager.getConnection(  "jdbc:mysql://127.0.0.1:3306/javaProject1",
                    "root",
                    "jayaknr@123");
            s=c.createStatement();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

}
