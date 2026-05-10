package university_management_system;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Detail extends javax.swing.JFrame {   
    public Detail() {
        initComponents();
        
        
    }
 
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        AddNew = new javax.swing.JMenu();
        Add_Teacher = new javax.swing.JMenuItem();
        Add_Student = new javax.swing.JMenuItem();
        Details = new javax.swing.JMenu();
        Student_Detail = new javax.swing.JMenuItem();
        Teacher_Detail = new javax.swing.JMenuItem();
        Attendance = new javax.swing.JMenu();
        S_Attendance = new javax.swing.JMenuItem();
        T_Attendance = new javax.swing.JMenuItem();
        AttendanceDetails = new javax.swing.JMenu();
        S_A_Detail = new javax.swing.JMenuItem();
        T_A_Detail = new javax.swing.JMenuItem();
        Examination = new javax.swing.JMenu();
        jMenuItem8 = new javax.swing.JMenuItem();
        Marks = new javax.swing.JMenuItem();
        jMenuItem1 = new javax.swing.JMenuItem();
        Update = new javax.swing.JMenu();
        Update_Student = new javax.swing.JMenuItem();
        Update_Teacher = new javax.swing.JMenuItem();
        FeeDetails = new javax.swing.JMenu();
        Fee_Structure = new javax.swing.JMenuItem();
        Fee_Form = new javax.swing.JMenuItem();
        Fee_Detail = new javax.swing.JMenuItem();
        Utility = new javax.swing.JMenu();
        Notepad = new javax.swing.JMenuItem();
        Calculator = new javax.swing.JMenuItem();
        Browser = new javax.swing.JMenuItem();
        About = new javax.swing.JMenu();
        jMenuItem19 = new javax.swing.JMenuItem();
        Exit = new javax.swing.JMenu();
        EXIT = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/university_management_system/smiu2.jpg"))); // NOI18N
        jLabel1.setText("jLabel1");

        AddNew.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        AddNew.setForeground(new java.awt.Color(255, 51, 204));
        AddNew.setText("  Add New  ");
        AddNew.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        Add_Teacher.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Add_Teacher.setText("Teacher");
        Add_Teacher.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        Add_Teacher.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Add_TeacherActionPerformed(evt);
            }
        });
        AddNew.add(Add_Teacher);

        Add_Student.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Add_Student.setText("Student");
        Add_Student.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        Add_Student.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Add_StudentActionPerformed(evt);
            }
        });
        AddNew.add(Add_Student);

        jMenuBar1.add(AddNew);

        Details.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Details.setForeground(new java.awt.Color(51, 204, 0));
        Details.setText("   Details   ");
        Details.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        Student_Detail.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Student_Detail.setText("Student Details");
        Student_Detail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Student_DetailActionPerformed(evt);
            }
        });
        Details.add(Student_Detail);

        Teacher_Detail.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Teacher_Detail.setText("Teacher Details");
        Teacher_Detail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Teacher_DetailActionPerformed(evt);
            }
        });
        Details.add(Teacher_Detail);

        jMenuBar1.add(Details);

        Attendance.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Attendance.setForeground(new java.awt.Color(0, 204, 0));
        Attendance.setText("   Take Attendance   ");
        Attendance.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        S_Attendance.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        S_Attendance.setText("Student Attendance");
        S_Attendance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                S_AttendanceActionPerformed(evt);
            }
        });
        Attendance.add(S_Attendance);

        T_Attendance.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        T_Attendance.setText("Teacher Attendance");
        T_Attendance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                T_AttendanceActionPerformed(evt);
            }
        });
        Attendance.add(T_Attendance);

        jMenuBar1.add(Attendance);

        AttendanceDetails.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        AttendanceDetails.setForeground(new java.awt.Color(0, 204, 0));
        AttendanceDetails.setText("   Attendance Details   ");
        AttendanceDetails.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        S_A_Detail.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        S_A_Detail.setText("Student Attendance Detail");
        S_A_Detail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                S_A_DetailActionPerformed(evt);
            }
        });
        AttendanceDetails.add(S_A_Detail);

        T_A_Detail.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        T_A_Detail.setText("Teacher Attendance Detail");
        T_A_Detail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                T_A_DetailActionPerformed(evt);
            }
        });
        AttendanceDetails.add(T_A_Detail);

        jMenuBar1.add(AttendanceDetails);

        Examination.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Examination.setForeground(new java.awt.Color(0, 204, 0));
        Examination.setText("   Examination   ");
        Examination.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        jMenuItem8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jMenuItem8.setText("Examination Details");
        jMenuItem8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem8ActionPerformed(evt);
            }
        });
        Examination.add(jMenuItem8);

        Marks.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Marks.setText("Enter Marks");
        Marks.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MarksActionPerformed(evt);
            }
        });
        Examination.add(Marks);

        jMenuItem1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jMenuItem1.setText("Student Marks Detail");
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem1ActionPerformed(evt);
            }
        });
        Examination.add(jMenuItem1);

        jMenuBar1.add(Examination);

        Update.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Update.setForeground(new java.awt.Color(0, 204, 0));
        Update.setText("   Update    ");
        Update.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        Update_Student.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Update_Student.setText("Update Student");
        Update_Student.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Update_StudentActionPerformed(evt);
            }
        });
        Update.add(Update_Student);

        Update_Teacher.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Update_Teacher.setText("Update Teacher");
        Update_Teacher.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Update_TeacherActionPerformed(evt);
            }
        });
        Update.add(Update_Teacher);

        jMenuBar1.add(Update);

        FeeDetails.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        FeeDetails.setForeground(new java.awt.Color(0, 204, 0));
        FeeDetails.setText("   Fee Details   ");
        FeeDetails.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        Fee_Structure.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Fee_Structure.setText("Fee Structure");
        Fee_Structure.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Fee_StructureActionPerformed(evt);
            }
        });
        FeeDetails.add(Fee_Structure);

        Fee_Form.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Fee_Form.setText("Student Fee Form");
        Fee_Form.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Fee_FormActionPerformed(evt);
            }
        });
        FeeDetails.add(Fee_Form);

        Fee_Detail.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Fee_Detail.setText("Fee Paid Detail");
        Fee_Detail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Fee_DetailActionPerformed(evt);
            }
        });
        FeeDetails.add(Fee_Detail);

        jMenuBar1.add(FeeDetails);

        Utility.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Utility.setForeground(new java.awt.Color(0, 204, 0));
        Utility.setText("   Utility   ");
        Utility.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        Notepad.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Notepad.setText("Notepad");
        Notepad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NotepadActionPerformed(evt);
            }
        });
        Utility.add(Notepad);

        Calculator.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Calculator.setText("Calculator");
        Calculator.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CalculatorActionPerformed(evt);
            }
        });
        Utility.add(Calculator);

        Browser.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Browser.setText("Web Browser");
        Browser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BrowserActionPerformed(evt);
            }
        });
        Utility.add(Browser);

        jMenuBar1.add(Utility);

        About.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        About.setForeground(new java.awt.Color(204, 0, 204));
        About.setText("    About    ");
        About.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        jMenuItem19.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jMenuItem19.setText("About us");
        jMenuItem19.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem19ActionPerformed(evt);
            }
        });
        About.add(jMenuItem19);

        jMenuBar1.add(About);

        Exit.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Exit.setForeground(new java.awt.Color(255, 0, 0));
        Exit.setText("    Exit     ");
        Exit.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ExitActionPerformed(evt);
            }
        });

        EXIT.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        EXIT.setText("Exit");
        EXIT.setMinimumSize(new java.awt.Dimension(500, 50));
        EXIT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EXITActionPerformed(evt);
            }
        });
        Exit.add(EXIT);

        jMenuBar1.add(Exit);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1192, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Add_TeacherActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Add_TeacherActionPerformed
        // TODO add your handling code here:
        New_Student_1 n1 = new New_Student_1();
        n1.setVisible(true);
        dispose();
        
        
    }//GEN-LAST:event_Add_TeacherActionPerformed

    private void Add_StudentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Add_StudentActionPerformed
        // TODO add your handling code here:
          New_Student n = new New_Student();
          n.setVisible(true);
          dispose();
        
    }//GEN-LAST:event_Add_StudentActionPerformed

    private void Teacher_DetailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Teacher_DetailActionPerformed
        // TODO add your handling code here:
          Teacher_Detail td = new Teacher_Detail();
          td.setVisible(true);
          dispose();
        
    }//GEN-LAST:event_Teacher_DetailActionPerformed

    private void Update_StudentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Update_StudentActionPerformed
        // TODO add your handling code here:
          Update_Student us = new Update_Student();
          us.setVisible(true);
          dispose();
        
        
    }//GEN-LAST:event_Update_StudentActionPerformed

    private void Update_TeacherActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Update_TeacherActionPerformed
        // TODO add your handling code here:
          Update_Teacher ut = new Update_Teacher();
          ut.setVisible(true);
          dispose();
        
    }//GEN-LAST:event_Update_TeacherActionPerformed

    private void T_A_DetailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_T_A_DetailActionPerformed
        // TODO add your handling code here:
        T_A_Detail tad = new T_A_Detail();
        tad.setVisible(true);
        dispose();
    }//GEN-LAST:event_T_A_DetailActionPerformed

    private void BrowserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BrowserActionPerformed
        // TODO add your handling code here:
     
        try{ 
            Desktop.getDesktop().browse(new URL("http://www.google.com").toURI());
        }catch(Exception e){
        }
    }//GEN-LAST:event_BrowserActionPerformed

    private void ExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExitActionPerformed
        // TODO add your handling code here:

    }//GEN-LAST:event_ExitActionPerformed

    private void Student_DetailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Student_DetailActionPerformed
        // TODO add your handling code here:
         Student_Detail sd = null;
        try {
            sd = new Student_Detail();
        } catch (SQLException ex) {
            Logger.getLogger(Detail.class.getName()).log(Level.SEVERE, null, ex);
        }
         sd.setVisible(true);
         dispose();
    }//GEN-LAST:event_Student_DetailActionPerformed

    private void S_AttendanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_S_AttendanceActionPerformed
        // TODO add your handling code here:
        S_Attendance sa = new S_Attendance();
        sa.setVisible(true);
        dispose();
        
    }//GEN-LAST:event_S_AttendanceActionPerformed

    private void T_AttendanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_T_AttendanceActionPerformed
        // TODO add your handling code here:
        T_Attendance ta = new T_Attendance();
        ta.setVisible(true);
        dispose();
        
    }//GEN-LAST:event_T_AttendanceActionPerformed

    private void S_A_DetailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_S_A_DetailActionPerformed
        // TODO add your handling code here:
        S_A_Detail sad = new S_A_Detail();
        sad.setVisible(true);
        dispose();
        
    }//GEN-LAST:event_S_A_DetailActionPerformed

    private void EXITActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EXITActionPerformed
        // TODO add your handling code here:

        System.exit(0);
    }//GEN-LAST:event_EXITActionPerformed

    private void Fee_StructureActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Fee_StructureActionPerformed
        // TODO add your handling code here:
        Fee_Structure fs = new Fee_Structure();
        fs.setVisible(true);
        dispose();
        
        
    }//GEN-LAST:event_Fee_StructureActionPerformed

    private void Fee_FormActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Fee_FormActionPerformed
        // TODO add your handling code here:
        S_Fee_Form f = new S_Fee_Form();
        f.setVisible(true);
        dispose();
        
        
        
    }//GEN-LAST:event_Fee_FormActionPerformed

    private void MarksActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MarksActionPerformed
        // TODO add your handling code here:
        S_Marks m = null;
        try {
            m = new S_Marks();
        } catch (SQLException ex) {
            Logger.getLogger(Detail.class.getName()).log(Level.SEVERE, null, ex);
        }
        m.setVisible(true);
        dispose();
        
        
    }//GEN-LAST:event_MarksActionPerformed

    private void jMenuItem8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem8ActionPerformed
        // TODO add your handling code here:
        Examination_Detail ed = new Examination_Detail();
        ed.setVisible(true);
        dispose();
        
        

    }//GEN-LAST:event_jMenuItem8ActionPerformed

    private void CalculatorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CalculatorActionPerformed
        // TODO add your handling code here:
        Runtime rTime = Runtime.getRuntime();
        
        try {
            rTime.exec("calc");
        } catch (IOException ex) {
            System.out.println(ex);           
        }
    }//GEN-LAST:event_CalculatorActionPerformed

    private void NotepadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NotepadActionPerformed
        // TODO add your handling code here:
         Runtime rTime = Runtime.getRuntime();
        
        try {
            rTime.exec("notepad");
        } catch (IOException ex) {
            System.out.println(ex);           
        }
        
        
        
    }//GEN-LAST:event_NotepadActionPerformed

    private void Fee_DetailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Fee_DetailActionPerformed
        // TODO add your handling code here:
        Fee_Paid_Detail fpd = null;
        try {
            fpd = new Fee_Paid_Detail();
        } catch (SQLException ex) {
            Logger.getLogger(Detail.class.getName()).log(Level.SEVERE, null, ex);
        }
        fpd.setVisible(true);
        dispose();
        
    }//GEN-LAST:event_Fee_DetailActionPerformed

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        // TODO add your handling code here:
        Student_Marks_Detail smd = null;
        try {
            smd = new Student_Marks_Detail();
        } catch (SQLException ex) {
            Logger.getLogger(Detail.class.getName()).log(Level.SEVERE, null, ex);
        }
        smd.setVisible(true);
        dispose();
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void jMenuItem19ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem19ActionPerformed
        // TODO add your handling code here:
        About a = new About();
        a.setVisible(true);
        dispose();
        
        
    }//GEN-LAST:event_jMenuItem19ActionPerformed

    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> {
            new Detail().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu About;
    private javax.swing.JMenu AddNew;
    private javax.swing.JMenuItem Add_Student;
    private javax.swing.JMenuItem Add_Teacher;
    private javax.swing.JMenu Attendance;
    private javax.swing.JMenu AttendanceDetails;
    private javax.swing.JMenuItem Browser;
    private javax.swing.JMenuItem Calculator;
    private javax.swing.JMenu Details;
    private javax.swing.JMenuItem EXIT;
    private javax.swing.JMenu Examination;
    private javax.swing.JMenu Exit;
    private javax.swing.JMenu FeeDetails;
    private javax.swing.JMenuItem Fee_Detail;
    private javax.swing.JMenuItem Fee_Form;
    private javax.swing.JMenuItem Fee_Structure;
    private javax.swing.JMenuItem Marks;
    private javax.swing.JMenuItem Notepad;
    private javax.swing.JMenuItem S_A_Detail;
    private javax.swing.JMenuItem S_Attendance;
    private javax.swing.JMenuItem Student_Detail;
    private javax.swing.JMenuItem T_A_Detail;
    private javax.swing.JMenuItem T_Attendance;
    private javax.swing.JMenuItem Teacher_Detail;
    private javax.swing.JMenu Update;
    private javax.swing.JMenuItem Update_Student;
    private javax.swing.JMenuItem Update_Teacher;
    private javax.swing.JMenu Utility;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem19;
    private javax.swing.JMenuItem jMenuItem8;
    // End of variables declaration//GEN-END:variables
}
