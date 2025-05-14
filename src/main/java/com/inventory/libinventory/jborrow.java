/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.inventory.libinventory;

import java.awt.HeadlessException;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import org.mindrot.jbcrypt.BCrypt;

/**
 *
 * @author user
 */
public class jborrow extends javax.swing.JFrame {
 private static int mouseX, mouseY; // Store mouse position
    public String sbtring;
    public String update;
    public String acc1;
    private jtransaction transactionForm;
    public String stnm;
    /**
     * Creates new form jborrow
     */
    public jborrow(String acc, String sn, jtransaction transactionForm) {
       
        initComponents();
        this.stnm = sn;
        this.acc1 = acc;
        tdstudid.setText(acc);
        this.transactionForm = transactionForm;
        
        populateForm();
        setLocationRelativeTo(null);
        
         jPanel2.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                mouseX = e.getX();
                mouseY = e.getY();
            }
        });
    }
    public jborrow() {
       
        initComponents();
        
        setLocationRelativeTo(null);
        
         jPanel2.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                mouseX = e.getX();
                mouseY = e.getY();
            }
        });
        jPanel2.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                // Get the parent JFrame
                JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(jPanel2);
                if (frame != null) { // Ensure frame exists
                    int x = frame.getLocation().x + e.getX() - mouseX;
                    int y = frame.getLocation().y + e.getY() - mouseY;
                    frame.setLocation(x, y);
                }
            }
        });
    }
    
    public void populateForm() {
    try (Connection conn = jtransaction.DatabaseConnection.connectDB()) {
        if (conn == null) {
            JOptionPane.showMessageDialog(null, "Database Connection Failed!");
            return;
        }

        // Get user info from users_acc where user = acc1
        String userQuery = "SELECT lname, sname, mi, sx, course, user FROM users_acc WHERE user = ?";
        PreparedStatement userStmt = conn.prepareStatement(userQuery);
        userStmt.setString(1, acc1);
        ResultSet userRs = userStmt.executeQuery();

        if (userRs.next()) {
            String name = userRs.getString("lname") + ", " +
                          userRs.getString("sname") + " " +
                          userRs.getString("mi") + ". " +
                          userRs.getString("sx");
            String studid = userRs.getString("user");
            String depart = userRs.getString("course");

            // Pre-fill the form fields
            tdstudid.setText(studid);
            tdname.setText(name);
            tddepart.setText(depart);
        } else {
            JOptionPane.showMessageDialog(null, "User not found: " + acc1);
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Database error while populating form: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
     public class DatabaseConnection {
        private static final String URL = "jdbc:mysql://localhost:3306/libinven";
        private static final String USER = "root";
        private static final String PASSWORD = "";

        public static Connection connectDB() {
            Connection conn = null;
            try {
                Class.forName("com.mysql.cj.jdbc.Driver"); // Load MySQL Driver
                conn = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Database Connected!");
            } catch (ClassNotFoundException e) {
                System.out.println("MySQL JDBC Driver Not Found!");
            } catch (SQLException e) {
                System.out.println("Connection Failed!");
            }
            return conn;
        }
    }
    
     public void refreshInventory() {
        transactionForm.populateTable();  // Call the populateTable method in jinventory to refresh the data
        transactionForm.populateTable2();
    }
    

   
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jColorChooser1 = new javax.swing.JColorChooser();
        jDialog1 = new javax.swing.JDialog();
        jPanel2 = new javax.swing.JPanel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel1 = new javax.swing.JLabel();
        tdname = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        tdstudid = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        ddate = new com.toedter.calendar.JDateChooser();
        btnborr = new javax.swing.JButton();
        btncancel = new javax.swing.JButton();
        tddepart = new javax.swing.JTextField();

        javax.swing.GroupLayout jDialog1Layout = new javax.swing.GroupLayout(jDialog1.getContentPane());
        jDialog1.getContentPane().setLayout(jDialog1Layout);
        jDialog1Layout.setHorizontalGroup(
            jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jDialog1Layout.setVerticalGroup(
            jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel2.setBackground(new java.awt.Color(218, 228, 238));
        jPanel2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel1.setText("BORROW ITEM");

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel2.setText("NAME:");

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel3.setText("STUDENT ID:");

        tdstudid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tdstudidActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel4.setText("DEPARTMENT:");

        jLabel5.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel5.setText("DUE DATE:");

        btnborr.setText("Borrow Item");
        btnborr.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        btnborr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnborrActionPerformed(evt);
            }
        });

        btncancel.setText("Cancel");
        btncancel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        btncancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncancelActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(ddate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(tdname)
                            .addComponent(tdstudid)
                            .addComponent(tddepart)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addGap(14, 14, 14)
                                .addComponent(btnborr, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                                .addComponent(btncancel, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(19, 19, 19))
                            .addComponent(jLabel2)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))))
                .addContainerGap(26, Short.MAX_VALUE))
            .addComponent(jSeparator1)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 9, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(tdname, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tdstudid, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tddepart, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ddate, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btncancel, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnborr, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 27, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tdstudidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tdstudidActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tdstudidActionPerformed

       private void clearFields() {
        tdname.setText("");
        tdstudid.setText("");
        tddepart.setText("");
        ddate.setDate(null);  
    }
    
    
    private void btnborrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnborrActionPerformed
        
          try (Connection conn = jtransaction.DatabaseConnection.connectDB()) {
            if (conn == null) {
                JOptionPane.showMessageDialog(null, "Database Connection Failed!");
                return;
            }
        

        // Get book info from tblbooks based on sn
        String bookQuery = "SELECT fd, sn, cat, qt, ad, snum FROM tblbooks WHERE sn = ?";
        PreparedStatement bookStmt = conn.prepareStatement(bookQuery);
        bookStmt.setString(1, stnm);
        ResultSet bookRs = bookStmt.executeQuery();

        if (!bookRs.next()) {
            JOptionPane.showMessageDialog(null, "Book not found with SN: " + stnm);
            return;
        }

        String fd = bookRs.getString("fd");
        String cat = bookRs.getString("cat");
        int qt = bookRs.getInt("qt");
        java.sql.Date ad = bookRs.getDate("ad");
        String snum = bookRs.getString("snum");

        // Now get user info from users_acc where user = acc
        String userQuery = "SELECT lname, sname, mi, sx, course, user FROM users_acc WHERE user = ?";
        PreparedStatement userStmt = conn.prepareStatement(userQuery);
        userStmt.setString(1, acc1);  // <== Use 'acc' as the login-based identifier
        ResultSet userRs = userStmt.executeQuery();

        if (!userRs.next()) {
            JOptionPane.showMessageDialog(null, "User account not found: " + acc1);
            return;
        }

        String name = userRs.getString("lname") + ", " + userRs.getString("sname") + " " + userRs.getString("mi") + ". " + userRs.getString("sx");
        String studid = userRs.getString("user");
        String depart = userRs.getString("course");

        // Insert into tblborrow
        String insertQuery = "INSERT INTO tblborrow (fd, sn, cat, qt, ad, snum, name, depart, bor_date, due_date) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement insertStmt = conn.prepareStatement(insertQuery);

        insertStmt.setString(1, fd);
        insertStmt.setString(2, stnm);
        insertStmt.setString(3, cat);
        insertStmt.setInt(4, qt);
        insertStmt.setDate(5, ad);
        insertStmt.setString(6, snum);
        insertStmt.setString(7, name);
        
        insertStmt.setString(8, depart);
        insertStmt.setDate(9, new java.sql.Date(System.currentTimeMillis())); // current date as bor_date
        insertStmt.setDate(10, new java.sql.Date(ddate.getDate().getTime())); // due_date from date picker

        int rowsInserted = insertStmt.executeUpdate();
        if (rowsInserted > 0) {
            // ✅ Update rm to IN USE
            String updateQuery = "UPDATE tblbooks SET rm = ? WHERE sn = ?";
            PreparedStatement updateStmt = conn.prepareStatement(updateQuery);
            updateStmt.setString(1, "IN USE");
            updateStmt.setString(2, stnm);
            updateStmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Book borrowed successfully!");
            clearFields();
            refreshInventory();
        } else {
            JOptionPane.showMessageDialog(null, "Failed to borrow book!", "Error", JOptionPane.ERROR_MESSAGE);
        }
        
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    } catch (NullPointerException npe) {
        JOptionPane.showMessageDialog(null, "Please make sure all fields and dates are properly filled.", "Error", JOptionPane.ERROR_MESSAGE);
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(null, "Unexpected error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    }//GEN-LAST:event_btnborrActionPerformed

    private void btncancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncancelActionPerformed
        this.dispose();
    }//GEN-LAST:event_btncancelActionPerformed

   
    
  
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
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
            java.util.logging.Logger.getLogger(jborrow.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(jborrow.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(jborrow.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(jborrow.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

         java.awt.EventQueue.invokeLater(() -> {
            new jborrow().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnborr;
    private javax.swing.JButton btncancel;
    private com.toedter.calendar.JDateChooser ddate;
    private javax.swing.JColorChooser jColorChooser1;
    private javax.swing.JDialog jDialog1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTextField tddepart;
    private javax.swing.JTextField tdname;
    private javax.swing.JTextField tdstudid;
    // End of variables declaration//GEN-END:variables
}
