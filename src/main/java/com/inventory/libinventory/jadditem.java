package com.inventory.libinventory;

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
import java.text.ParseException;
import java.text.SimpleDateFormat;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import javax.swing.text.MaskFormatter;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author user
 */
public class jadditem extends javax.swing.JFrame {
    private static int mouseX, mouseY; // Store mouse position
    public String sbtring;
    public String update;
    private jinventory inventoryForm;
    public jadditem() {
        
       initComponents(); // Initialize UI components first!
       setLocationRelativeTo(null); // Center window after components are initialized
       this.sbtring = "Guest";
       setLabelIcon();
       
       txtrec.setEditable(false);
       txtrec.setText(sbtring);
   
        try {
        MaskFormatter usersnum = new MaskFormatter("########"); // Allows exactly 8 digits
        usersnum.setValidCharacters("0123456789"); // Allow only numbers
        txtqt.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(usersnum));
        } catch (ParseException e) {
            e.printStackTrace();
        }
        
        try {
            MaskFormatter snFormatter = new MaskFormatter("########"); // Allows exactly 8 digits
            snFormatter.setValidCharacters("0123456789"); // Only numbers allowed
            txtsn.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(snFormatter));
        } catch (ParseException e) {
            e.printStackTrace();
        }
        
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
    
    public jadditem(String sbtring, String update,jinventory inventoryForm) {
        initComponents(); // Initialize UI components first!
        this.update = update;
        lblForm.setText(update);
        setLocationRelativeTo(null); 
        this.sbtring = sbtring;
        txtrec.setEditable(false);
        txtrec.setText(sbtring);
        this.inventoryForm = inventoryForm;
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
    public jadditem(String update, String sn, String fd, String cat, String ad, String qt, String rm, String snum, Object parent) {
       initComponents(); // Initialize UI
       setLocationRelativeTo(null); // Center form
       this.update = update;
       setLabelIcon();
       
       // Check if parent is a valid jinventory instance
       if (parent instanceof jinventory) {
           this.inventoryForm = (jinventory) parent; // Store reference properly
       } else {
           this.inventoryForm = null; // Handle null case
       }

       // Populate text fields with selected row data
       lblForm.setText(update);
       txtsn.setText(sn);
       txtfd.setText(fd);
       cbcat.setSelectedItem(cat);

       // Convert String to Date for txtad (date field)
       try {
           java.util.Date parsedDate = new SimpleDateFormat("yyyy-MM-dd").parse(ad);
           txtad.setDate(parsedDate);
       } catch (ParseException e) {
           e.printStackTrace(); // Log error for debugging
       }

       txtqt.setText(qt);
       cbrm.setSelectedItem(rm);
       txtrec.setText(snum);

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
    
    private void setLabelIcon() {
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
    }
    
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        lblForm = new javax.swing.JLabel();
        btnclose = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtad = new com.toedter.calendar.JDateChooser();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtfd = new javax.swing.JTextArea();
        txtsn = new javax.swing.JFormattedTextField();
        txtqt = new javax.swing.JFormattedTextField();
        txtrec = new javax.swing.JFormattedTextField();
        cbcat = new javax.swing.JComboBox<>();
        cbrm = new javax.swing.JComboBox<>();
        btnaccept = new javax.swing.JButton();
        btncancel = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        setType(java.awt.Window.Type.POPUP);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(51, 153, 0));

        lblForm.setBackground(new java.awt.Color(255, 255, 255));
        lblForm.setFont(new java.awt.Font("Courier New", 3, 18)); // NOI18N
        lblForm.setForeground(new java.awt.Color(255, 255, 255));
        lblForm.setText("ADD ITEM FORM");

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
                .addComponent(lblForm)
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

        jLabel2.setText("Serial Number:");

        jLabel3.setText("Full Description:");

        jLabel4.setText("Categiories:");

        jLabel5.setText("Acquisition Date:");

        jLabel6.setText("Remarks:");

        jLabel7.setText("Recorded by:");

        jLabel8.setText("Quantity:");

        txtad.setMaxSelectableDate(new java.util.Date(253370739710000L));

        txtfd.setColumns(20);
        txtfd.setRows(5);
        jScrollPane1.setViewportView(txtfd);

        txtsn.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#"))));

        txtqt.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#######"))));

        txtrec.setForeground(new java.awt.Color(255, 51, 51));
        txtrec.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#"))));
        txtrec.setText("yes");
        txtrec.setDisabledTextColor(new java.awt.Color(204, 0, 0));
        txtrec.setEnabled(false);

        cbcat.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "CITCS: Operating System", "CITCS: Database System", "CITCS: Java", "CITCS: C++", "CTCS: HTML", "CITCS: Introduction to Networks", "CITCS: Digital Design", "Politics", "Economics", "Law", "Criminology", "Goverment", "Psychology", "Sociology", "Biology", "Antropology", "English", "Accounting", "General Education", "Arts", "Mass Cummunication", "Filipino", "Algebra", "Calculus ", "Music", "PE ", "Religion", "Research", "Science", "Physics", "Philippine Literature", "Accounting", " ", " ", " " }));
        cbcat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbcatActionPerformed(evt);
            }
        });

        cbrm.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "AVAILABLE", "UNAVAILABLE", " " }));

        btnaccept.setText("OK");
        btnaccept.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        btnaccept.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnacceptActionPerformed(evt);
            }
        });

        btncancel.setText("CANCEL");
        btncancel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        btncancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncancelActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addComponent(jLabel3)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(jLabel6)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtsn, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel4)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(txtqt, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(26, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cbrm, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbcat, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtad, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel7)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtrec, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(btnaccept, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btncancel, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel2)
                        .addComponent(txtsn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel4)
                    .addComponent(cbcat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(cbrm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(34, 34, 34)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(txtqt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(23, 23, 23)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(txtad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel7)
                        .addComponent(txtrec, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btncancel)
                    .addComponent(btnaccept))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btncancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncancelActionPerformed
        this.dispose();
    }//GEN-LAST:event_btncancelActionPerformed

    private void cbcatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbcatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbcatActionPerformed

    private void btnacceptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnacceptActionPerformed
        try (Connection conn = jinventory.DatabaseConnection.connectDB()) {
            if (conn == null) {
                JOptionPane.showMessageDialog(null, "Database Connection Failed!");
                return;
            }

            // Ensure txtrec is not null before accessing its text
            String recText = (txtrec != null) ? txtrec.getText() : "";

            // Check if the form is for adding a new item or updating an existing one
            if (update.equals("ADD ITEM FORM")) {
                // Check if Serial Number already exists
                String checkUserQuery = "SELECT * FROM tblbooks WHERE sn = ?";
                try (PreparedStatement checkStmt = conn.prepareStatement(checkUserQuery)) {
                    checkStmt.setString(1, txtsn.getText());

                    try (ResultSet rs = checkStmt.executeQuery()) {
                        if (rs.next()) {
                            JOptionPane.showMessageDialog(null, "Serial Number already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }
                }

                // Insert new record into the database
                String insertQuery = "INSERT INTO tblbooks (fd, sn, cat, qt, ad, rm, snum) VALUES (?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement insertStmt = conn.prepareStatement(insertQuery)) {
                    insertStmt.setString(1, txtfd.getText());
                    insertStmt.setString(2, txtsn.getText());
                    insertStmt.setString(3, cbcat.getSelectedItem().toString());
                    insertStmt.setInt(4, Integer.parseInt(txtqt.getText())); // Assuming 'qt' is an integer
                    insertStmt.setDate(5, new java.sql.Date(txtad.getDate().getTime())); // Convert to SQL Date
                    insertStmt.setString(6, cbrm.getSelectedItem().toString());
                    insertStmt.setString(7, recText); // Use txtrec safely

                    int rowsInserted = insertStmt.executeUpdate();
                    if (rowsInserted > 0) {
                        JOptionPane.showMessageDialog(null, "Book added successfully!");
                        clearFields();
                        refreshInventory();
                    } else {
                        JOptionPane.showMessageDialog(null, "Failed to add book!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Invalid number format for quantity!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else if (update.equals("UPDATE ITEM FORM")) {
                // Update the record if the form is for updating an existing item
                String updateQuery = "UPDATE tblbooks SET fd = ?, cat = ?, qt = ?, ad = ?, rm = ?, snum = ? WHERE sn = ?";
                try (PreparedStatement updateStmt = conn.prepareStatement(updateQuery)) {
                    updateStmt.setString(1, txtfd.getText());
                    updateStmt.setString(2, cbcat.getSelectedItem().toString());
                    updateStmt.setInt(3, Integer.parseInt(txtqt.getText())); // Assuming 'qt' is an integer
                    updateStmt.setDate(4, new java.sql.Date(txtad.getDate().getTime())); // Convert to SQL Date
                    updateStmt.setString(5, cbrm.getSelectedItem().toString());
                    updateStmt.setString(6, recText); // Use txtrec safely
                    updateStmt.setString(7, txtsn.getText()); // Match with Serial Number to identify the record

                    int rowsUpdated = updateStmt.executeUpdate();
                    if (rowsUpdated > 0) {
                            JOptionPane.showMessageDialog(null, "Book updated successfully!");

                            if (inventoryForm != null) {
                                inventoryForm.populateTable(); // ✅ Refresh table in main form
                            } else {
                                JOptionPane.showMessageDialog(null, "⚠️ Parent reference is null! Check how `jadditem` is opened.", "Error", JOptionPane.ERROR_MESSAGE);
                            }

                            this.dispose(); // ✅ Close update form
                    
                    } else {
                        JOptionPane.showMessageDialog(null, "Failed to update book!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Invalid number format for quantity!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Unexpected error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnacceptActionPerformed

    private void btncloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncloseActionPerformed
        this.dispose();
    }//GEN-LAST:event_btncloseActionPerformed

    private void clearFields() {
        txtfd.setText("");
        txtsn.setText("");
        cbcat.setSelectedIndex(0);  // Reset combo box to first option
        txtqt.setText("");
        txtad.setDate(null);  // Reset date picker
        cbrm.setSelectedIndex(0);  // Reset combo box to first option
        txtrec.setText("");  // Reset txtrec field
    }
    
   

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
            java.util.logging.Logger.getLogger(jadditem.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(jadditem.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(jadditem.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(jadditem.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new jadditem().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnaccept;
    public javax.swing.JButton btncancel;
    public javax.swing.JButton btnclose;
    public javax.swing.JComboBox<String> cbcat;
    public javax.swing.JComboBox<String> cbrm;
    public javax.swing.JLabel jLabel2;
    public javax.swing.JLabel jLabel3;
    public javax.swing.JLabel jLabel4;
    public javax.swing.JLabel jLabel5;
    public javax.swing.JLabel jLabel6;
    public javax.swing.JLabel jLabel7;
    public javax.swing.JLabel jLabel8;
    public javax.swing.JPanel jPanel1;
    public javax.swing.JPanel jPanel2;
    public javax.swing.JScrollPane jScrollPane1;
    public javax.swing.JLabel lblForm;
    public com.toedter.calendar.JDateChooser txtad;
    public javax.swing.JTextArea txtfd;
    public javax.swing.JFormattedTextField txtqt;
    public javax.swing.JFormattedTextField txtrec;
    public javax.swing.JFormattedTextField txtsn;
    // End of variables declaration//GEN-END:variables
}
