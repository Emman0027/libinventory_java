package com.inventory.libinventory;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.HeadlessException;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import org.mindrot.jbcrypt.BCrypt;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author user
 */
public class jdelete extends javax.swing.JFrame {
    private static int mouseX, mouseY; // Store mouse position
    public String sbtring;
    public String update;
    public String acc;
    private jinventory inventoryForm;
    
    public jdelete() {
        
       initComponents(); // Initialize UI components first!
       setLocationRelativeTo(null); // Center window after components are initialized
       this.sbtring = "Guest";
        setLabelIcon();
        jPanel3.setOpaque(false);
        jPanel3.setBackground(new Color(255, 255, 255, 200)); // Adjust alpha (last value) from 0 to 255
         System.out.println(acc);
    }
    
    
    public jdelete(String acc, String sbtring, Object parent) {
       initComponents(); // Initialize UI
       setLocationRelativeTo(null); // Center form
       // Check if parent is a valid jinventory instance
       if (parent instanceof jinventory) {
           this.inventoryForm = (jinventory) parent; // Store reference properly
       } else {
           this.inventoryForm = null; // Handle null case
       }
       this.sbtring = sbtring;
       this.acc = acc;
       System.out.println(acc);
       setLabelIcon();
       // Add mouse listener to make jpanel_form draggable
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
               JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(jPanel2);
               if (frame != null) { // Ensure frame exists
                   int x = frame.getLocation().x + e.getX() - mouseX;
                   int y = frame.getLocation().y + e.getY() - mouseY;
                   frame.setLocation(x, y);
               }
           }
       });
   }

       
   private void setLabelIcon() {
    URL imageUrl = getClass().getClassLoader().getResource("plmunbldng2.png");

    if (imageUrl != null) {
        Image backgroundImage = new ImageIcon(imageUrl).getImage();

        // Create a new JPanel that draws the background
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        };

        backgroundPanel.setLayout(null); // so your existing components keep their positions

        // Move all existing components from content pane to background panel
        Component[] components = getContentPane().getComponents();
        for (Component comp : components) {
            backgroundPanel.add(comp);
        }

        setContentPane(backgroundPanel); // replace content pane with background panel
        revalidate();
        repaint();
        
        
         // Load the image from resources
       
          URL imageUrlh = getClass().getClassLoader().getResource("btnclose.png");

        if (imageUrlh != null) {
           
            ImageIcon originalIconh = new ImageIcon(imageUrlh);

            // Scale the image to fit JLabel
          
            int labelWidthh = btnclose.getWidth();
            int labelHeighth = btnclose.getHeight();

            if (labelWidthh > 0 && labelHeighth > 0 ) { // Ensure JLabel has valid dimensions
               
                Image scaledImageh = originalIconh.getImage().getScaledInstance(labelWidthh, labelHeighth, Image.SCALE_SMOOTH);
                ImageIcon scaledIconh = new ImageIcon(scaledImageh);

                btnclose.setIcon(scaledIconh);

            }
        } else {
            System.out.println("Error: Image not found!");
        }
    } else {
        System.out.println("Image not found.");
    }
}

 

      public void refreshInventory() {
        inventoryForm.populateTable();  // Call the populateTable method in jinventory to refresh the data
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
    
    
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jYearChooser1 = new com.toedter.calendar.JYearChooser();
        jPanel2 = new javax.swing.JPanel();
        lblForm = new javax.swing.JLabel();
        btnclose = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        btndelete = new java.awt.Button();
        jpass = new javax.swing.JPasswordField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("LibInven");
        setUndecorated(true);
        setResizable(false);
        setType(java.awt.Window.Type.POPUP);

        jPanel2.setBackground(new java.awt.Color(51, 153, 0));

        lblForm.setBackground(new java.awt.Color(255, 255, 255));
        lblForm.setFont(new java.awt.Font("Courier New", 3, 18)); // NOI18N
        lblForm.setForeground(new java.awt.Color(255, 255, 255));
        lblForm.setText("DELETE FORM");

        btnclose.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btnclose.setFocusable(false);
        btnclose.setMargin(new java.awt.Insets(5, 5, 5, 5));
        btnclose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncloseActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblForm, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnclose, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnclose, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblForm))
                .addContainerGap())
        );

        jPanel3.setBackground(new java.awt.Color(153, 153, 153));

        btndelete.setLabel("CONFIRM");
        btndelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btndeleteActionPerformed(evt);
            }
        });

        jpass.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        jLabel1.setFont(new java.awt.Font("Gill Sans MT", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Are you sure you want to delete this form?");
        jLabel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));

        jLabel2.setFont(new java.awt.Font("Gill Sans MT", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("To confirm deletion, please enter your password below:");
        jLabel2.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(190, 190, 190)
                .addComponent(btndelete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 463, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jpass, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(135, 135, 135))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jpass, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addComponent(btndelete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(21, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(32, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 13, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btncloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncloseActionPerformed
        this.dispose();
    }//GEN-LAST:event_btncloseActionPerformed

    private void btndeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndeleteActionPerformed
          try {
            String serialNumber = sbtring; // ✅ Replace with actual serial number variable
            String account = acc;          // ✅ Replace with actual account/user variable
            String passwordInput = String.valueOf(jpass.getPassword()).trim();

            System.out.println(account);
            if (serialNumber == null || serialNumber.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Serial number is required to delete!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (account == null || account.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Account value is required to delete!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (passwordInput == null || passwordInput.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Password is required!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/libinven";
            String dbUser = "root";
            String dbPass = "";

            try (Connection conn = DriverManager.getConnection(url, dbUser, dbPass)) {

                // Step 1: Check if the user exists
                String checkUserQuery = "SELECT pass FROM users WHERE user = ?";
                try (PreparedStatement pstmt = conn.prepareStatement(checkUserQuery)) {
                    pstmt.setString(1, account);
                    try (ResultSet rs = pstmt.executeQuery()) {
                        if (rs.next()) {
                            String storedPassword = rs.getString("pass");

                            // ✅ Use BCrypt to verify password
                            if (BCrypt.checkpw(passwordInput, storedPassword)) {

                                // Step 2: Proceed to delete
                                String deleteQuery = "DELETE FROM tblbooks WHERE sn = ?";
                                try (PreparedStatement deleteStmt = conn.prepareStatement(deleteQuery)) {
                                    deleteStmt.setString(1, serialNumber);
                                    int rowsDeleted = deleteStmt.executeUpdate();
                                    if (rowsDeleted > 0) {
                                        JOptionPane.showMessageDialog(null, "Book deleted successfully!");

                                        if (inventoryForm != null) {
                                            inventoryForm.populateTable();
                                        } else {
                                            JOptionPane.showMessageDialog(null, "⚠️ Parent reference is null! Check how `jadditem` is opened.", "Error", JOptionPane.ERROR_MESSAGE);
                                        }

                                        this.dispose(); // Close form
                                    } else {
                                        JOptionPane.showMessageDialog(null, "No book found with that Serial Number.", "Error", JOptionPane.ERROR_MESSAGE);
                                    }
                                }

                            } else {
                                JOptionPane.showMessageDialog(null, "Incorrect password!", "Error", JOptionPane.ERROR_MESSAGE);
                            }

                        } else {
                            JOptionPane.showMessageDialog(null, "User not found!", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }
            }

        } catch (ClassNotFoundException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (HeadlessException e) {
            JOptionPane.showMessageDialog(null, "Unexpected error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btndeleteActionPerformed


    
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
            java.util.logging.Logger.getLogger(jdelete.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(jdelete.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(jdelete.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(jdelete.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new jdelete().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnclose;
    public java.awt.Button btndelete;
    public javax.swing.JLabel jLabel1;
    public javax.swing.JLabel jLabel2;
    public javax.swing.JPanel jPanel2;
    public javax.swing.JPanel jPanel3;
    public com.toedter.calendar.JYearChooser jYearChooser1;
    public javax.swing.JPasswordField jpass;
    public javax.swing.JLabel lblForm;
    // End of variables declaration//GEN-END:variables
}
