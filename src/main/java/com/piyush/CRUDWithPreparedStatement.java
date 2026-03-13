package com.piyush;
import java.sql.*;
public class CRUDWithPreparedStatement {

    private static final String url = "jdbc:postgresql://localhost:5432/demo";
    private static final String username = "postgres";
    private static final String password = "Piyush0110";


    //CREATE

    public static void insertStudent(int sid, String sname, int marks){
        String sql = "INSERT INTO student VALUES(?,?,?)";
        try(Connection conn = DriverManager.getConnection(url,username,password);
            PreparedStatement pstmt = conn.prepareStatement(sql)){

            pstmt.setInt(1,sid);
            pstmt.setString(2,sname);
            pstmt.setInt(3,marks);

            int rows = pstmt.executeUpdate();
            System.out.println("inserted "+rows+"record(s)");

        }catch (SQLException e){
            System.out.println("Inserted error: "+e.getMessage());
        }
    }

    //READ
    public static void getStudent(int sid){
        String sql = "SELECT * FROM student WHERE sid=?";
        try(Connection conn = DriverManager.getConnection(url,username,password);
            PreparedStatement pstmt = conn.prepareStatement(sql)){

            pstmt.setInt(1,sid);
            ResultSet rs = pstmt.executeQuery();

            if(rs.next()){
                System.out.println("ID: "+rs.getInt("sid")+
                                   "Name: "+rs.getString("sname")+
                                   "Marks: "+rs.getInt("marks"));
            }else{
                System.out.println("Student not found");
            }
        }catch (Exception e){
            System.out.println("Select error: "+e.getMessage());
        }
    }

    //UPDATE

    public static void updateStudent(int sid, String newName, int newMarks){
        String sql = "UPDATE student SET sname=?,marks=? WHERE sid = ?";

        try(Connection conn = DriverManager.getConnection(url,username,password);
            PreparedStatement pstmt = conn.prepareStatement(sql)){

            pstmt.setString(1,newName);
            pstmt.setInt(2,newMarks);
            pstmt.setInt(3,sid);

            int rows = pstmt.executeUpdate();
            System.out.println("updated: "+rows+" record(s)");
        }catch (SQLException e){
            System.out.println("Updated error: "+e.getMessage());
        }
    }

    //Delete
    public static void deleteStudent(int sid){
        String sql = "DELETE FROm student WHERE sid=?";

        try(Connection conn = DriverManager.getConnection(url,username,password);
            PreparedStatement pstmt = conn.prepareStatement(sql)){

            pstmt.setInt(1,sid);

            int rows = pstmt.executeUpdate();
            System.out.println("Delete: "+rows+ " record(s)");

        }catch(SQLException e){
            System.out.println("Delete Error: "+e.getMessage());
        }
    }
}
