
package university_management_system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class University_Management_System {
    
    Connection con;
    Statement st;
    ResultSet rs;
    University_Management_System(){
            try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/smiu", "root", "");
            st = con.createStatement();
            System.out.println("Db is connected");

        } catch (ClassNotFoundException | SQLException e) {

            System.out.println(e);
        }

  }

    
    public ResultSet getstudent_detail(){
      String sql = "SELECT * FROM student_detail";
        try {
            rs = st.executeQuery(sql);
        } catch (SQLException ex) {
            java.util.logging.Logger.getLogger(University_Management_System.class.getName()).log(Level.SEVERE, null, ex);
        }
    return rs;
    }
    
    public ResultSet getteacher_detail(){
      String sql = "SELECT * FROM teacher_detail";
        try {
            rs = st.executeQuery(sql);
        } catch (SQLException ex) {
            java.util.logging.Logger.getLogger(University_Management_System.class.getName()).log(Level.SEVERE, null, ex);
        }
    return rs;
    }
    
  public ResultSet StudentKeyReleased(String S_Roll){
     
        String sql="select * from student_detail where S_Roll="+S_Roll;
        try {
            rs=st.executeQuery(sql);
        } catch (SQLException ex) {
            Logger.getLogger(University_Management_System.class.getName()).log(Level.SEVERE, null, ex);
        }
     return rs;
     }
  
  public ResultSet TeacherKeyReleased(String ID){
     
        String sql="Select * from teacher_detail where T_ID="+ID;
        try {
            rs=st.executeQuery(sql);
        } catch (SQLException ex) {
            Logger.getLogger(University_Management_System.class.getName()).log(Level.SEVERE, null, ex);
        }
     return rs;
     }
  
   public int UpdateSButton(String S_Name,String S_Email,String Date,String F_name,String Phone,String CNIC,String Course,String S_Roll) {
      String sql="UPDATE student_detail SET S_Name='"+S_Name+"',S_Email='"+S_Email+"',S_DOB='"+Date+"',F_Name='"+F_name+"',S_Phone='"+Phone+"',S_NIC='"+CNIC+"', S_Course='"+Course+"' WHERE S_Roll="+S_Roll;    
      int s=0; 
      try {
           // System.out.println(sql);
            s = st.executeUpdate(sql);
        } catch (SQLException ex) {
            Logger.getLogger(University_Management_System.class.getName()).log(Level.SEVERE, null, ex);
        }
        return s; 
    }
   
   public int UpdateTButton(String Name,String Email,String Date,String F_name,String Phone,String CNIC,String Course,String ID){
       String sql="UPDATE teacher_detail SET T_Name='"+Name+"',T_Email='"+Email+"',T_DOB='"+Date+"',T_F_Name='"+F_name+"',T_Phone='"+Phone+"',T_NIC='"+CNIC+"', T_Course='"+Course+"' WHERE T_ID="+ID;    
      int s=0; 
      try {
            s = st.executeUpdate(sql);
        } catch (SQLException ex) {
            Logger.getLogger(University_Management_System.class.getName()).log(Level.SEVERE, null, ex);
        }
       return s;
   }
   
   public ResultSet Student_Attendance(String Roll){
     
         String sql="Select * from student_detail where S_Roll="+Roll;
        try {
            rs=st.executeQuery(sql);
        } catch (SQLException ex) {
            Logger.getLogger(University_Management_System.class.getName()).log(Level.SEVERE, null, ex);
        }
     return rs;
     }
   
   public ResultSet Student_Attendance_Detail(){
      String sql = "SELECT * FROM student_attendance";
        try {
            rs = st.executeQuery(sql);
        } catch (SQLException ex) {
            java.util.logging.Logger.getLogger(University_Management_System.class.getName()).log(Level.SEVERE, null, ex);
        }
    return rs;
    }
   
    public ResultSet Teacher_Attendance(String ID){
     
         String sql="Select * from teacher_detail where T_ID="+ID;
        try {
            rs=st.executeQuery(sql);
        } catch (SQLException ex) {
            Logger.getLogger(University_Management_System.class.getName()).log(Level.SEVERE, null, ex);
        }
     return rs;
     }
    
    public ResultSet Teacher_Attendance_Detail(){
      String sql = "SELECT * FROM teacher_attendance";
        try {
            rs = st.executeQuery(sql);
        } catch (SQLException ex) {
            java.util.logging.Logger.getLogger(University_Management_System.class.getName()).log(Level.SEVERE, null, ex);
        }
    return rs;
    }
    
   
     public ResultSet RollKeyReleased(String Roll){
     
        String sql="select * from student_detail where S_Roll="+Roll;
        try {
            rs=st.executeQuery(sql);
        } catch (SQLException ex) {
            Logger.getLogger(University_Management_System.class.getName()).log(Level.SEVERE, null, ex);
        }
     return rs;
     }

   
    public static void main(String[] args) {
        University_Management_System ums = new University_Management_System(); 
    }

   
}
    

