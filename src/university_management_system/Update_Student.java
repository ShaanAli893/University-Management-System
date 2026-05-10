
package university_management_system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;


public class Update_Student extends javax.swing.JFrame {
    public Update_Student() {
        initComponents();
        
        
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        Update = new javax.swing.JButton();
        cancel = new javax.swing.JButton();
        s_name = new javax.swing.JTextField();
        f_name = new javax.swing.JTextField();
        s_email = new javax.swing.JTextField();
        s_phone = new javax.swing.JTextField();
        s_nic = new javax.swing.JTextField();
        s_course = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        s_roll = new javax.swing.JTextField();
        s_dob = new javax.swing.JTextField();
        a = new javax.swing.JLabel();
        Delete = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 3, 24)); // NOI18N
        jLabel1.setText(" Update Student Detail:");
        jLabel1.setBorder(javax.swing.BorderFactory.createEtchedBorder(javax.swing.border.EtchedBorder.RAISED));
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(264, 11, 293, 44));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setText("Phone");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(421, 166, 62, 29));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setText("Name");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(55, 126, 62, 29));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Course");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(305, 255, 62, 29));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setText("Email");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(55, 166, 62, 29));

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setText("Date of Birth");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(47, 207, -1, 29));

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setText("Father Name");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(421, 126, -1, 29));

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setText("CNIC");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(421, 207, 62, 29));

        Update.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        Update.setForeground(new java.awt.Color(0, 204, 0));
        Update.setText("Update");
        Update.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Update.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdateActionPerformed(evt);
            }
        });
        getContentPane().add(Update, new org.netbeans.lib.awtextra.AbsoluteConstraints(179, 406, 107, 37));

        cancel.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        cancel.setForeground(new java.awt.Color(255, 0, 0));
        cancel.setText("Cancel");
        cancel.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        cancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelActionPerformed(evt);
            }
        });
        getContentPane().add(cancel, new org.netbeans.lib.awtextra.AbsoluteConstraints(383, 406, 87, 37));

        s_name.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        s_name.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        s_name.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                s_nameActionPerformed(evt);
            }
        });
        getContentPane().add(s_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(154, 126, 213, 29));

        f_name.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        f_name.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        f_name.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                f_nameActionPerformed(evt);
            }
        });
        getContentPane().add(f_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(528, 126, 213, 29));

        s_email.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        s_email.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        s_email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                s_emailActionPerformed(evt);
            }
        });
        getContentPane().add(s_email, new org.netbeans.lib.awtextra.AbsoluteConstraints(154, 166, 213, 29));

        s_phone.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        s_phone.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        s_phone.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                s_phoneActionPerformed(evt);
            }
        });
        getContentPane().add(s_phone, new org.netbeans.lib.awtextra.AbsoluteConstraints(528, 166, 213, 29));

        s_nic.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        s_nic.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        s_nic.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                s_nicActionPerformed(evt);
            }
        });
        getContentPane().add(s_nic, new org.netbeans.lib.awtextra.AbsoluteConstraints(528, 207, 213, 29));

        s_course.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        s_course.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "BSCS", "IT", "BSSE", "LLB", "BBA", "BS Economics", " " }));
        s_course.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        s_course.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                s_courseActionPerformed(evt);
            }
        });
        getContentPane().add(s_course, new org.netbeans.lib.awtextra.AbsoluteConstraints(395, 257, 147, -1));

        jLabel7.setFont(new java.awt.Font("Tahoma", 2, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(102, 102, 102));
        jLabel7.setText("Search Student Roll Number");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(154, 80, 228, 28));

        s_roll.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        s_roll.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                s_rollKeyReleased(evt);
            }
        });
        getContentPane().add(s_roll, new org.netbeans.lib.awtextra.AbsoluteConstraints(421, 80, 187, -1));

        s_dob.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        s_dob.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(s_dob, new org.netbeans.lib.awtextra.AbsoluteConstraints(153, 206, 214, 31));

        a.setFont(new java.awt.Font("Tahoma", 3, 18)); // NOI18N
        a.setForeground(new java.awt.Color(0, 204, 0));
        getContentPane().add(a, new org.netbeans.lib.awtextra.AbsoluteConstraints(599, 30, 105, 32));

        Delete.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        Delete.setForeground(new java.awt.Color(255, 0, 255));
        Delete.setText("DELETE");
        Delete.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeleteActionPerformed(evt);
            }
        });
        getContentPane().add(Delete, new org.netbeans.lib.awtextra.AbsoluteConstraints(547, 406, 96, 37));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/university_management_system/darya-tryfanava-d55fhArDES0-unsplash.jpg"))); // NOI18N
        jLabel5.setText("jLabel5");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 850, 520));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void UpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateActionPerformed
        // TODO add your handling code here:
         University_Management_System ums = new University_Management_System();
        if (ums.UpdateSButton(s_name.getText(), s_email.getText(), s_dob.getText(), f_name.getText(), s_phone.getText(), s_nic.getText(), (String) s_course.getSelectedItem(),s_roll.getText()) ==1){
            JOptionPane.showMessageDialog(this, "Record Updated " + s_name.getText(), "update alert", 1);
        } else {
            JOptionPane.showMessageDialog(this, "Error", "update alert", 1);
        }
        
    }//GEN-LAST:event_UpdateActionPerformed

    private void cancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelActionPerformed
        // TODO add your handling code here
     Detail d = new Detail();
     d.setVisible(true);
     dispose();

    }//GEN-LAST:event_cancelActionPerformed

    private void s_nameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_s_nameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_s_nameActionPerformed

    private void f_nameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_f_nameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_f_nameActionPerformed

    private void s_emailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_s_emailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_s_emailActionPerformed

    private void s_phoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_s_phoneActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_s_phoneActionPerformed

    private void s_nicActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_s_nicActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_s_nicActionPerformed

    private void s_courseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_s_courseActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_s_courseActionPerformed
  
    
    private void s_rollKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_s_rollKeyReleased
        // TODO add your handling code here:                                            

        University_Management_System ums = new University_Management_System();
        ResultSet rs ;
            rs = ums.StudentKeyReleased(s_roll.getText());
        
        try {
            if (rs.next()) {

                s_name.setText(rs.getString("S_Name"));
                f_name.setText(rs.getString("F_Name"));
                s_phone.setText(rs.getString("S_Phone"));
                s_email.setText(rs.getString("S_Email"));
                s_nic.setText(rs.getString("S_NIC"));
                s_dob.setText(rs.getString("S_DOB"));
                s_course.setSelectedItem(rs.getString("S_Course"));

            }
            else if(!rs.next()){
                s_name.setText(" ");
                f_name.setText(" ");
                s_phone.setText(" ");
                s_email.setText(" ");
                s_nic.setText(" ");
                s_dob.setText(" ");
                s_course.setSelectedItem(" ");
                
               JOptionPane.showMessageDialog(this, "Roll Number not Exist!", "update alert", 1);
         
            }
        } catch (SQLException ex) {
            Logger.getLogger(Update_Student.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//GEN-LAST:event_s_rollKeyReleased

    private void DeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteActionPerformed
        // TODO add your handling code here:
        String S_Roll=s_roll.getText();

    try{
    
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/smiu","root","");
         Statement st=con.createStatement();
         st.executeUpdate("delete from student_detail where S_Roll='"+S_Roll+"'");
         JOptionPane.showMessageDialog(null,"Successfully Deleted");
         setVisible(true);
         } catch (SQLException ex) {
            Logger.getLogger(Update_Student.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }//GEN-LAST:event_DeleteActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        Update_Student us = new Update_Student();
        
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Update_Student.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Update_Student.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Update_Student.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Update_Student.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Update_Student().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Delete;
    private javax.swing.JButton Update;
    private javax.swing.JLabel a;
    private javax.swing.JButton cancel;
    private javax.swing.JTextField f_name;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JComboBox<String> s_course;
    private javax.swing.JTextField s_dob;
    private javax.swing.JTextField s_email;
    private javax.swing.JTextField s_name;
    private javax.swing.JTextField s_nic;
    private javax.swing.JTextField s_phone;
    private javax.swing.JTextField s_roll;
    // End of variables declaration//GEN-END:variables

}
