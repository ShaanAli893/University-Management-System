
package university_management_system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;


public class New_Student extends javax.swing.JFrame {

    
    public New_Student() {
        initComponents();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        submit = new javax.swing.JButton();
        cancel = new javax.swing.JButton();
        s_name = new javax.swing.JTextField();
        s_roll = new javax.swing.JTextField();
        f_name = new javax.swing.JTextField();
        s_email = new javax.swing.JTextField();
        s_phone = new javax.swing.JTextField();
        s_nic = new javax.swing.JTextField();
        s_course = new javax.swing.JComboBox<>();
        s_dob = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(51, 255, 0));
        jLabel1.setFont(new java.awt.Font("Tahoma", 3, 36)); // NOI18N
        jLabel1.setText(" Add Student Detail");
        jLabel1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 30, 371, 44));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 204, 0));
        jLabel2.setText("Phone");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 160, 62, 29));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 204, 0));
        jLabel3.setText("Name");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(55, 118, 62, 29));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 204, 0));
        jLabel4.setText("Course");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 240, 62, 29));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 204, 0));
        jLabel5.setText("Roll no:");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(55, 158, 62, 29));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 204, 0));
        jLabel6.setText("Email");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(55, 198, 62, 29));

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 204, 0));
        jLabel8.setText("Date of Birth");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 240, -1, 29));

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 204, 0));
        jLabel9.setText("Father Name");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 120, -1, 29));

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 204, 0));
        jLabel10.setText("CNIC");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 200, 62, 29));

        submit.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        submit.setForeground(new java.awt.Color(0, 204, 0));
        submit.setText("Submit");
        submit.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        submit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                submitActionPerformed(evt);
            }
        });
        getContentPane().add(submit, new org.netbeans.lib.awtextra.AbsoluteConstraints(264, 389, 125, 37));

        cancel.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        cancel.setForeground(new java.awt.Color(255, 0, 0));
        cancel.setText("Cancel");
        cancel.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        cancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelActionPerformed(evt);
            }
        });
        getContentPane().add(cancel, new org.netbeans.lib.awtextra.AbsoluteConstraints(484, 389, -1, 37));

        s_name.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        s_name.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        s_name.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                s_nameActionPerformed(evt);
            }
        });
        getContentPane().add(s_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(154, 118, 213, 29));

        s_roll.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        s_roll.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        s_roll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                s_rollActionPerformed(evt);
            }
        });
        getContentPane().add(s_roll, new org.netbeans.lib.awtextra.AbsoluteConstraints(154, 158, 213, 29));

        f_name.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        f_name.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        f_name.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                f_nameActionPerformed(evt);
            }
        });
        getContentPane().add(f_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 120, 213, 29));

        s_email.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        s_email.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        s_email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                s_emailActionPerformed(evt);
            }
        });
        getContentPane().add(s_email, new org.netbeans.lib.awtextra.AbsoluteConstraints(154, 198, 213, 29));

        s_phone.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        s_phone.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        s_phone.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                s_phoneActionPerformed(evt);
            }
        });
        getContentPane().add(s_phone, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 160, 213, 29));

        s_nic.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        s_nic.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        s_nic.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                s_nicActionPerformed(evt);
            }
        });
        getContentPane().add(s_nic, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 200, 213, 29));

        s_course.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        s_course.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "BSCS", "IT", "BSSE", "LLB", "BBA", "BS Economics", " " }));
        s_course.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        s_course.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                s_courseActionPerformed(evt);
            }
        });
        getContentPane().add(s_course, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 240, 125, -1));

        s_dob.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        s_dob.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(s_dob, new org.netbeans.lib.awtextra.AbsoluteConstraints(154, 240, 213, 29));

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/university_management_system/pexels-mayu-6348820.jpg"))); // NOI18N
        jLabel7.setText("jLabel7");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 850, 470));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void submitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_submitActionPerformed
        // TODO add your handling code here:
         // Date Date = null;
          
        String S_Name = s_name.getText();
        String S_Roll   = s_roll.getText();
        String S_Email = s_email.getText();
        String Date = s_dob.getText();
        String F_name = f_name.getText();
        String Phone = s_phone.getText();
        String CNIC  = s_nic.getText();
        String Course = (String) s_course.getSelectedItem();
        
         if("".equals(S_Name)||"".equals(S_Roll)||"".equals(S_Email)||"".equals(F_name)||"".equals(Phone)||"".equals(CNIC))
         {
              JOptionPane.showMessageDialog(this, "Fill the Form", "Alert!",2);
         
         } else {
               try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection  con = DriverManager.getConnection("jdbc:mysql://localhost:3306/smiu", "root", "");
            Statement st = con.createStatement();
           //*\\**--> S_Roll Number will not Repeat <--**//*\\
           String sqls="Select * from student_detail where S_Roll="+S_Roll;
                   ResultSet test;
                   test = st.executeQuery(sqls);
              if (test.next() ) {
                    JOptionPane.showMessageDialog(this,"Record Already Exist","Alert!",1);
                    System.exit(0);
               }else{
                  
          String query= "INSERT INTO student_detail(S_Name, F_Name, S_Roll, S_Phone, S_Email, S_NIC, S_DOB, S_Course) VALUES ('"+S_Name+"','"+F_name+"','"+S_Roll+"','"+Phone+"','"+S_Email+"','"+CNIC+"','"+Date+"','"+Course+"')";
          int rs = st.executeUpdate(query);
          JOptionPane.showMessageDialog(this,"Submitted","Good Luck",3);
                }
              } catch (Exception e) {
                  JOptionPane.showMessageDialog(this, "Connection ERROR!");
                }          
        }
          
    }//GEN-LAST:event_submitActionPerformed

    private void cancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelActionPerformed
        // TODO add your handling code here
     Detail d = new Detail();
     d.setVisible(true);
     dispose();
   
    }//GEN-LAST:event_cancelActionPerformed

    private void s_nameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_s_nameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_s_nameActionPerformed

    private void s_rollActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_s_rollActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_s_rollActionPerformed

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

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        New_Student ns = new New_Student();
        
        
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
            java.util.logging.Logger.getLogger(New_Student.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(New_Student.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(New_Student.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(New_Student.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new New_Student().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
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
    private javax.swing.JButton submit;
    // End of variables declaration//GEN-END:variables

  
}
