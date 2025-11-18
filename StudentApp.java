package org.example;

import java.sql.*;
import java.util.Scanner;

public class StudentApp {
    public static Scanner scan=new Scanner(System.in);
    public static Conn conn=new Conn();
    public static void main(String[] args) {
         start();
    }
    public static void start(){
        while(true){
            System.out.println("Enter 1 for the new Student");
            System.out.println("Enter 2 for update the details");
            System.out.println("Enter 3 to show Student Details");
            System.out.println("Enter 4 to show all students details");
            System.out.println("Enter 5 to exit");
            System.out.println("Enter your operation:");
            int option=scan.nextInt();
            scan.nextLine();
            switch(option){
                case 1:
                    newStudent();
                    break;
                case 2:
                    updateDetails();
                    break;
                case 3:
                    showStudentData();
                    break;
                case 4:
                    showAllStudentsDetails();
                case 5:
                    return;
                default:
                    System.out.println("Entered wrong option try again");
                    break;
            }
        }
    }

    public static void newStudent(){
        try{
            System.out.println("Enter Student name:");
            String name=scan.nextLine();
            System.out.println("Enter school name:");
            String school=scan.nextLine();
            System.out.println("Enter village name:");
            String village=scan.nextLine();
            System.out.println("Enter Student father name:");
            String f_name=scan.nextLine();
            System.out.println("Enter Student mother name:");
            String m_name=scan.nextLine();
            System.out.println("Enter parents contact number:");
            String ph_number=scan.nextLine();

            String query= "select *from studentData where stu_name='"+name+"'";
            ResultSet rs=conn.s.executeQuery(query);
            if(rs.next()){
                System.out.println("user already exist___");
            }else{
                String query1="insert into studentData(stu_name,stu_school,stu_village,father_name,mother_name,parent_ph) values (?,?,?,?,?,?)";
                PreparedStatement ps=conn.c.prepareStatement(query1);
                ps.setString(1,name);
                ps.setString(2,school);
                ps.setString(3,village);
                ps.setString(4,f_name);
                ps.setString(5,m_name);
                ps.setString(6,ph_number);
                ps.executeUpdate();
                System.out.println("Student updated successfully");
                String query2= "select *from studentData where stu_name='"+name+"'";
                ResultSet rs2=conn.s.executeQuery(query2);
                int id=0;
                if(rs2.next()){
                    id=rs2.getInt("stu_id");
                }
                System.out.println("IMP : OUR REGISTRATION NUMBER IS : "+"U25ID"+id);
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }


    }

    public static void updateDetails(){
        System.out.println("Enter student registration id:");
        String res_id=scan.nextLine();
        int id=Integer.parseInt(res_id.substring(5));
        boolean flag=true;
        try{
        String oName;
        String oSchool;
        String oVillage;
        String oFName;
        String oMName;
        String oPhNum;
        ResultSet rs=conn.s.executeQuery("select *from studentData where stu_id='"+id+"'");
        if(rs.next()){
            oName=rs.getString("stu_name");
            oSchool=rs.getString("stu_school");
            oVillage=rs.getString("stu_village");
            oFName=rs.getString("father_name");
            oMName=rs.getString("mother_name");
            oPhNum=rs.getString("parent_ph");
        }else{
            System.out.println("no record Exist");
            return;
        }
        while(flag) {
            System.out.println("welcome "+res_id+" select a option to change:");
            System.out.println("Enter 1 to update student name");
            System.out.println("Enter 2 to update student school");
            System.out.println("Enter 3 to update student village");
            System.out.println("Enter 4 to update student fathers name");
            System.out.println("Enter 5 to update student mothers name");
            System.out.println("Enter 6 to update student contact number");
            System.out.println("Enter 7 to save changes");

            int choice = scan.nextInt();
            scan.nextLine();
            String q;
            switch (choice) {
                case 1:
                    System.out.println("Enter new name to update : ");
                    String nName = scan.nextLine();
                    ResultSet rs1 = conn.s.executeQuery("select *from studentData where stu_name='" + nName + "'");
                    if (rs1.next()) {
                        System.out.println(nName+" is already exist");
                        break;
                    }else{
                        q="update studentData set stu_name='"+nName+"' where stu_id='"+id+"'";
                        conn.s.executeUpdate(q);
                        System.out.println(oName+" is successfully updated to "+nName);
                    }
                    break;
                case 2:
                    System.out.println("Enter new school name to update : ");
                    String nSchool = scan.nextLine();
                    q="update studentData set stu_school='"+nSchool+"' where stu_id='"+id+"'";
                    conn.s.executeUpdate(q);
                    System.out.println(oSchool+" is successfully updated to "+nSchool);
                    break;
                case 3:
                    System.out.println("Enter new village name to update : ");
                    String nVillage = scan.nextLine();
                    q="update studentData set stu_village='"+nVillage+"' where stu_id='"+id+"'";
                    conn.s.executeUpdate(q);
                    System.out.println(oVillage+" is successfully updated to "+nVillage);
                    break;
                case 4:
                    System.out.println("Enter fathers name to update : ");
                    String nFName = scan.nextLine();
                    q="update studentData set father_name='"+nFName+"' where stu_id='"+id+"'";
                    conn.s.executeUpdate(q);
                    System.out.println(oFName+" is successfully updated to "+nFName);
                    break;
                case 5:
                    System.out.println("Enter mothers name to update : ");
                    String nMName = scan.nextLine();
                    q="update studentData set mother_name='"+nMName+"' where stu_id='"+id+"'";
                    conn.s.executeUpdate(q);
                    System.out.println(oMName+" is successfully updated to "+nMName);
                    break;
                case 6:
                    System.out.println("Enter new phone number to update : ");
                    String nPhNum = scan.nextLine();
                    q="update studentData set parent_ph='"+nPhNum+"' where stu_id='"+id+"'";
                    conn.s.executeUpdate(q);
                    System.out.println(oPhNum+" is successfully updated to "+nPhNum);
                    break;
                case 7:
                    flag = false;
                    break;
                default:
                    System.out.println("pls enter correct option try again");
                    break;
            }
        }

        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void showStudentData(){
        System.out.println("Enter student registration id:");
        String res_id=scan.nextLine();
        int id=Integer.parseInt(res_id.substring(5));
        try{
            String query="Select *from studentData where stu_id='"+id+"'";
            ResultSet rs=conn.s.executeQuery(query);
            while(rs.next()){
                // Print header
                System.out.printf("%-5s %-20s %-20s %-15s %-15s %-15s %-12s",
                        "ID", "Name", "School", "Village", "Father", "Mother", "Phone");
                System.out.println("-----------------------------------------------------------------------------------------------------");
                // Print data row
                System.out.printf("%-5s %-20s %-20s %-15s %-15s %-15s %-12s",
                        rs.getInt("stu_id"),
                        rs.getString("stu_name"),
                        rs.getString("stu_school"),
                        rs.getString("stu_village"),
                        rs.getString("father_name"),
                        rs.getString("mother_name"),
                        rs.getString("parent_ph"));
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void showAllStudentsDetails(){
        try{
            String query="Select *from studentData";
            ResultSet rs=conn.s.executeQuery(query);
            // Print header
            System.out.printf("%-5s %-20s %-20s %-15s %-15s %-15s %-12s",
                    "ID", "Name", "School", "Village", "Father", "Mother", "Phone");
            System.out.println("-----------------------------------------------------------------------------------------------------");
            while(rs.next()){
                // Print data row
                System.out.printf("%-5d %-20s %-20s %-15s %-15s %-15s %-12s",
                        rs.getInt("stu_id"),
                        rs.getString("stu_name"),
                        rs.getString("stu_school"),
                        rs.getString("stu_village"),
                        rs.getString("father_name"),
                        rs.getString("mother_name"),
                        rs.getString("parent_ph"));
                System.out.println();
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }


}
