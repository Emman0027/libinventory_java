/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.inventory.libinventory;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
/**
 *
 * @author user
 */
public class jtransaction extends javax.swing.JFrame {
    private String account;
    private TableRowSorter<DefaultTableModel> rowSorter;
    /**
     * Creates new form jdashboard
     */
    public jtransaction(){
        
        initComponents();
        setLocationRelativeTo(null);
        setLabelIcon();
        populateTable(); // Populate Available Table
        populateTable2();// Populate Borrow Table
        populateTable3();// Populate Records Table
        setButtonDesign();
         updateClock();
         this.account = "Guest";
        jaccount.setText("User: " + account);
        
        updateTableHeaders3();
        
        setButtonDesign();
        // Add Listener to Update Pie Chart When Table Changes
         URL imageUrl = getClass().getClassLoader().getResource("plmun_logo.png");
        if (imageUrl != null) {
            ImageIcon img = new ImageIcon(imageUrl);
            setIconImage(img.getImage());
        } else {
            System.out.println("Image not found! Check the path.");
        }
    }
    public jtransaction(String account) {
        initComponents();
        this.account = account;
        setLocationRelativeTo(null);
        setLabelIcon();
        populateTable(); // Populate Available Table
        populateTable2();// Populate Borrow Table
        populateTable3();// Populate Records Table
        setButtonDesign();
         updateClock();
        jaccount.setText("User: " + account);
        
        updateTableHeaders3();
        
        setButtonDesign();
        // Add Listener to Update Pie Chart When Table Changes
         URL imageUrl = getClass().getClassLoader().getResource("plmun_logo.png");
        if (imageUrl != null) {
            ImageIcon img = new ImageIcon(imageUrl);
            setIconImage(img.getImage());
        } else {
            System.out.println("Image not found! Check the path.");
        }
        
        
    }
    
    private void updateClock() {
    // Create a Timer to update every second (1000 ms)
    Timer timer = new Timer(1000, (ActionEvent e) -> {
        // Get current date and time
        SimpleDateFormat formatter = new SimpleDateFormat("hh:mm:ss a");
        Date now = new Date();
        String timeString = formatter.format(now);
        
        // Set time to JLabel
        lblclock.setText(timeString);
    });

    timer.start(); // Start the Timer
}

    
   private void setButtonDesign(){
        btnhide.setFocusPainted(false);  // Remove focus border
        btnhide.setBorderPainted(false); // Remove border
        btnhide.setContentAreaFilled(false); // Remove background color
        
        btnclose.setFocusPainted(false);  // Remove focus border
        btnclose.setBorderPainted(false); // Remove border
        btnclose.setContentAreaFilled(false); // Remove background color
        
       
      
        jdash.setFocusPainted(false);  // Remove focus border
        jdash.setContentAreaFilled(false); // Remove background color
        
        jinven.setFocusPainted(false);  // Remove focus border
        jinven.setContentAreaFilled(false); // Remove background color
        
        jtrans.setFocusPainted(false);  // Remove focus border
        jtrans.setContentAreaFilled(false); // Remove background color
        
        jexit.setFocusPainted(false);  // Remove focus border
        jexit.setContentAreaFilled(false); // Remove background color
        
        
    }
    
    
    public class DatabaseConnection {
        private static final String URL = "jdbc:mysql://localhost:3306/libinven"; // FIXED (removed ';')
        private static final String USER = "root";
        private static final String PASSWORD = "";

        public static Connection connectDB() {
            Connection conn = null;
            try {
                Class.forName("com.mysql.cj.jdbc.Driver"); // Load MySQL Driver
                conn = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Database Connescted!");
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
        URL imageUrl = getClass().getClassLoader().getResource("plmun_logo.png");
        URL imageUrlc = getClass().getClassLoader().getResource("btnhide.png");
          URL imageUrlh = getClass().getClassLoader().getResource("btnclose.png");
        if (imageUrl != null) {
            ImageIcon originalIcon = new ImageIcon(imageUrl);
            ImageIcon originalIconc = new ImageIcon(imageUrlc);
            ImageIcon originalIconh = new ImageIcon(imageUrlh);
            // Scale the image to fit JLabel
            int labelWidth = jLabel1.getWidth();
            int labelHeight = jLabel1.getHeight();
            int labelWidthc = btnhide.getWidth();
            int labelHeightc = btnhide.getHeight();
            int labelWidthh = btnclose.getWidth();
            int labelHeighth = btnclose.getHeight();

            if (labelWidth > 0 && labelHeight > 0 && labelWidthh > 0 && labelHeighth > 0 && labelWidthc > 0 && labelHeightc > 0) { // Ensure JLabel has valid dimensions
                Image scaledImage = originalIcon.getImage().getScaledInstance(labelWidth, labelHeight, Image.SCALE_SMOOTH);
                ImageIcon scaledIcon = new ImageIcon(scaledImage);
                Image scaledImagec = originalIconc.getImage().getScaledInstance(labelWidthc, labelHeightc, Image.SCALE_SMOOTH);
                ImageIcon scaledIconc = new ImageIcon(scaledImagec);
                Image scaledImageh = originalIconh.getImage().getScaledInstance(labelWidthh, labelHeighth, Image.SCALE_SMOOTH);
                ImageIcon scaledIconh = new ImageIcon(scaledImageh);

                // Set the new icon
                jLabel1.setIcon(scaledIcon);
                 btnhide.setIcon(scaledIconc);
                btnclose.setIcon(scaledIconh);
            }
        } else {
            System.out.println("Error: Image not found!");
        }
    }
    
    // AVAILALE TABLE
    public final void populateTable() {
        DefaultTableModel model = new DefaultTableModel();
        model.setDataVector(new Object[][] {}, new Object[] {
            "SERIAL NUMBER", "FULL DESCRIPTION", "CATEGORIES", "ACQUISITION DATE", 
            "QUANTITY", "STUDENT NUMBER", "BORROW"
        });

        try (Connection conn = jtransaction.DatabaseConnection.connectDB()) {
            String query = "SELECT sn, fd, cat, ad, qt, snum FROM tblbooks WHERE rm = 'AVAILABLE'";
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[] {
                    rs.getString("sn"), rs.getString("fd"), rs.getString("cat"), rs.getString("ad"),
                    rs.getInt("qt"), rs.getString("snum"), "Borrow"
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error fetching data from database!");
        }

        tAvailable.setModel(model);
        tAvailable.setAutoCreateRowSorter(true);
        rowSorter = new TableRowSorter<>(model);
        tAvailable.setRowSorter(rowSorter);
        tAvailable.getColumn("BORROW").setCellRenderer(new ButtonRenderer());
        tAvailable.getColumn("BORROW").setCellEditor(new ButtonEditor(new JCheckBox(), "Borrow", tAvailable, this));
    }

    // BORROWED TABLE
    public void populateTable2() {
    DefaultTableModel model = new DefaultTableModel();
    model.setDataVector(new Object[][] {}, new Object[] {
        "SERIAL NUMBER", "FULL DESCRIPTION", "CATEGORIES", "ACQUISITION DATE", 
        "QUANTITY", "STUDENT NUMBER", "STUDENT NAME", "DEPARTMENT", 
        "BORROWED DATE", "DUE DATE", "RETURN"
    });

    try (Connection conn = jtransaction.DatabaseConnection.connectDB()) {
        String query = "SELECT sn, fd, cat, ad, qt, snum, name, depart, bor_date, due_date FROM tblborrow";
        PreparedStatement stmt = conn.prepareStatement(query);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            model.addRow(new Object[] {
                rs.getString("sn"), rs.getString("fd"), rs.getString("cat"), rs.getString("ad"),
                rs.getInt("qt"), rs.getString("snum"), rs.getString("name"), rs.getString("depart"),
                rs.getString("bor_date"), rs.getString("due_date"), "Return"
            });
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error fetching data from database!\n" + e.getMessage());
    }

    tBorrowed.setModel(model);
    tBorrowed.setAutoCreateRowSorter(true);
    rowSorter = new TableRowSorter<>(model);
    tBorrowed.setRowSorter(rowSorter);

    // Fix: Use "RETURN" instead of "BORROW"
    tBorrowed.getColumn("RETURN").setCellRenderer(new ButtonRenderer());
    tBorrowed.getColumn("RETURN").setCellEditor(new ButtonEditor(new JCheckBox(), "Return", tBorrowed, this));
}




   // RECORDS TABLE
    private void populateTable3() {
        DefaultTableModel model = new DefaultTableModel();
        model.setDataVector(new Object[][] {}, new Object[] {
            "SERIAL NUMBER", "FULL DESCRIPTION", "CATEGORIES", "ACQUISITION DATE", 
            "QUANTITY", "STUDENT NUMBER", "STUDENT NAME", "DEPARTMENT", 
            "BORROWED DATE", "DUE DATE", "RETURNED DATE", "RECORDED BY"
        });

        try (Connection conn = DatabaseConnection.connectDB()) {
            if (conn == null) {
                JOptionPane.showMessageDialog(null, "Database Connection Failed!");
                return;
            }

            String query = "SELECT sn, fd, cat, ad, qt, snum, name, depart, bor_date, due_date, ret_date, recordedby FROM tblrecords"; 
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[] {
                    rs.getString("sn"), rs.getString("fd"), rs.getString("cat"), rs.getString("ad"),
                    rs.getInt("qt"), rs.getString("snum"), rs.getString("name"), rs.getString("depart"),
                    rs.getString("bor_date"), rs.getString("due_date"), rs.getString("ret_date"), rs.getString("recordedby")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error fetching data from database!\n" + e.getMessage());
        }

        tLogRecords.setModel(model);
        tLogRecords.setAutoCreateRowSorter(true);
        TableRowSorter<TableModel> rowSorter2 = new TableRowSorter<>(model);
        tLogRecords.setRowSorter(rowSorter2);
    }





   class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            setText((value == null) ? "" : value.toString());
            return this;
        }
    }

    class ButtonEditor extends DefaultCellEditor {
        protected JButton button;
        private String label;
        private boolean isPushed;
        private final String actionType;
        private final JTable table;
        private final jtransaction parent;

        public ButtonEditor(JCheckBox checkBox, String actionType, JTable table, jtransaction parent) {
            super(checkBox);
            this.actionType = actionType;
            this.table = table;
            this.parent = parent;

            button = new JButton();
            button.setOpaque(true);
            button.addActionListener(e -> fireEditingStopped());
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                boolean isSelected, int row, int column) {
            label = (value == null) ? "" : value.toString();
            button.setText(label);
            isPushed = true;
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            if (isPushed) {
                int selectedRow = table.getSelectedRow();

                if (selectedRow != -1) {
                    int modelRow = table.convertRowIndexToModel(selectedRow); // fix for sorted table
                    String sn = table.getModel().getValueAt(modelRow, 0).toString();
                    String acc = jaccount.getText().replace("User: ", "");

                    if (actionType.equals("Borrow")) {
                        jborrow borrow = new jborrow(acc, sn, parent);
                        borrow.setVisible(true);
                    } else if (actionType.equals("Return")) {
                        String recorderName = JOptionPane.showInputDialog(parent, "Enter name to record return:", "Record Return", JOptionPane.PLAIN_MESSAGE);

                        if (recorderName != null && !recorderName.trim().isEmpty()) {
                            try (Connection conn = jtransaction.DatabaseConnection.connectDB()) {
                                // Insert into tblrecords
                                String updateQuery = "INSERT INTO tblrecords (sn, fd, cat, ad, qt, snum, name, depart, bor_date, due_date, ret_date, recordedby) " +
                                                     "SELECT sn, fd, cat, ad, qt, snum, name, depart, bor_date, due_date, ?, ? FROM tblborrow WHERE sn = ?";
                                PreparedStatement stmt = conn.prepareStatement(updateQuery);
                                stmt.setString(1, java.time.LocalDate.now().toString()); // current date
                                stmt.setString(2, recorderName);
                                stmt.setString(3, sn);

                                int rows = stmt.executeUpdate();

                                if (rows > 0) {
                                    // ✅ Update tblbooks rm to AVAILABLE
                                    String updateBook = "UPDATE tblbooks SET rm = 'AVAILABLE' WHERE sn = ?";
                                    PreparedStatement updateStmt = conn.prepareStatement(updateBook);
                                    updateStmt.setString(1, sn);
                                    updateStmt.executeUpdate();

                                    // 🔴 Delete from tblborrow
                                    String deleteQuery = "DELETE FROM tblborrow WHERE sn = ?";
                                    PreparedStatement delStmt = conn.prepareStatement(deleteQuery);
                                    delStmt.setString(1, sn);
                                    delStmt.executeUpdate();

                                    JOptionPane.showMessageDialog(parent, "Return recorded successfully.");
                                    parent.populateTable2(); // refresh borrowed list
                                    parent.populateTable3(); // refresh records
                                } else {
                                    JOptionPane.showMessageDialog(parent, "Failed to record return.");
                                }

                            } catch (Exception e) {
                                JOptionPane.showMessageDialog(parent, "Database Error:\n" + e.getMessage());
                            }
                        } else {
                            JOptionPane.showMessageDialog(parent, "Recording name is required.");
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "⚠️ No row selected!", "Error", JOptionPane.WARNING_MESSAGE);
                }
            }

            isPushed = false;
            return label;
        }

        @Override
        public boolean stopCellEditing() {
            isPushed = false;
            return super.stopCellEditing();
        }
    }





private void updateTableHeaders3() {
    DefaultTableModel model = (DefaultTableModel) tLogRecords.getModel();
    
    // Ensure headers match EXACTLY with populateTable() order
    String[] newColumnNames = {"SERIAL NUMBER", "FULL DESCRIPTION", "CATEGORIES", "ACQUISITION DATE", "QUANTITY", "REMARKS", "STUDENT NUMBER"};
    
    model.setColumnIdentifiers(newColumnNames);
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jaccount = new javax.swing.JLabel();
        lblclock = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnhide = new javax.swing.JButton();
        btnclose = new javax.swing.JButton();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tAvailable = new javax.swing.JTable();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tBorrowed = new javax.swing.JTable();
        jPanel6 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tLogRecords = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jdash = new javax.swing.JButton();
        jinven = new javax.swing.JButton();
        jtrans = new javax.swing.JButton();
        jexit = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LibInven");
        setBackground(new java.awt.Color(51, 204, 0));
        setUndecorated(true);
        setPreferredSize(new java.awt.Dimension(1149, 665));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(null));
        jPanel2.setPreferredSize(new java.awt.Dimension(1149, 665));

        jPanel3.setBackground(new java.awt.Color(0, 102, 0));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(null));
        jPanel3.setPreferredSize(new java.awt.Dimension(909, 645));

        jaccount.setFont(new java.awt.Font("Courier New", 1, 18)); // NOI18N
        jaccount.setForeground(new java.awt.Color(255, 255, 255));
        jaccount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jaccount.setText("account");

        lblclock.setBackground(new java.awt.Color(255, 255, 255));
        lblclock.setFont(new java.awt.Font("Courier New", 3, 18)); // NOI18N
        lblclock.setForeground(new java.awt.Color(255, 255, 255));
        lblclock.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblclock.setText("clock");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("T R A N S A C T I O N");

        btnhide.setToolTipText("");
        btnhide.setBorder(javax.swing.BorderFactory.createLineBorder(null));
        btnhide.setFocusable(false);
        btnhide.setMargin(new java.awt.Insets(5, 5, 5, 5));
        btnhide.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnhideActionPerformed(evt);
            }
        });

        btnclose.setBorder(javax.swing.BorderFactory.createLineBorder(null));
        btnclose.setFocusable(false);
        btnclose.setMargin(new java.awt.Insets(5, 5, 5, 5));
        btnclose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncloseActionPerformed(evt);
            }
        });

        jPanel4.setBackground(new java.awt.Color(153, 153, 255));

        tAvailable.setFont(new java.awt.Font("Courier New", 0, 12)); // NOI18N
        tAvailable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4", "Title 5", "Title 6", "Title 7", "Title 8", "Title 9", "Title 10", "Title 11", "Title 12"
            }
        ));
        tAvailable.setRowMargin(5);
        jScrollPane1.setViewportView(tAvailable);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 485, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Available Books", jPanel4);

        jPanel5.setBackground(new java.awt.Color(255, 204, 204));

        tBorrowed.setFont(new java.awt.Font("Courier New", 0, 12)); // NOI18N
        tBorrowed.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4", "Title 5", "Title 6", "Title 7", "Title 8", "Title 9", "Title 10", "Title 11", "Title 12"
            }
        ));
        tBorrowed.setRowMargin(5);
        jScrollPane2.setViewportView(tBorrowed);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2)
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 485, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Borrowed Books", jPanel5);

        jPanel6.setBackground(new java.awt.Color(255, 102, 102));

        jScrollPane3.setBackground(new java.awt.Color(255, 102, 102));
        jScrollPane3.setPreferredSize(new java.awt.Dimension(452, 420));

        tLogRecords.setFont(new java.awt.Font("Courier New", 0, 12)); // NOI18N
        tLogRecords.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4", "Title 5", "Title 6", "Title 7", "Title 8", "Title 9", "Title 10", "Title 11", "Title 12"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tLogRecords.setRowMargin(5);
        jScrollPane3.setViewportView(tLogRecords);

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 485, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Log Records", jPanel6);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jTabbedPane1)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jaccount)
                            .addComponent(lblclock))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 233, Short.MAX_VALUE)
                        .addComponent(jLabel2)
                        .addGap(297, 297, 297)
                        .addComponent(btnhide, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 0, 0)
                .addComponent(btnclose, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jaccount)
                                .addGap(7, 7, 7)
                                .addComponent(lblclock))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(14, 14, 14)
                                .addComponent(jLabel2))))
                    .addComponent(btnhide, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnclose, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(42, Short.MAX_VALUE))
        );

        jTabbedPane1.getAccessibleContext().setAccessibleName("Available Books");

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(null));
        jPanel1.setPreferredSize(new java.awt.Dimension(211, 597));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        jLabel1.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);

        jdash.setText("DASHBOARD");
        jdash.setBorder(javax.swing.BorderFactory.createLineBorder(null));
        jdash.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jdashActionPerformed(evt);
            }
        });

        jinven.setText("INVENTORY");
        jinven.setBorder(javax.swing.BorderFactory.createLineBorder(null));
        jinven.setFocusable(false);
        jinven.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jinvenActionPerformed(evt);
            }
        });

        jtrans.setText("TRANSACTION");
        jtrans.setBorder(javax.swing.BorderFactory.createLineBorder(null));
        jtrans.setEnabled(false);
        jtrans.setSelected(true);

        jexit.setText("EXIT");
        jexit.setBorder(javax.swing.BorderFactory.createLineBorder(null));
        jexit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jexitActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jexit, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jtrans, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jinven, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jdash, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(19, 19, 19))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(jdash, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37)
                .addComponent(jinven, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37)
                .addComponent(jtrans, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37)
                .addComponent(jexit, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 651, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        getAccessibleContext().setAccessibleName("inventory");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jexitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jexitActionPerformed
             jlogin login = new jlogin();
                login.setVisible(true);
                this.dispose();
 
    }//GEN-LAST:event_jexitActionPerformed

    private void jdashActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jdashActionPerformed
               jdashboard dashboard = new jdashboard(account);
               dashboard.setVisible(true);
                this.dispose();
    }//GEN-LAST:event_jdashActionPerformed

    private void btnhideActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnhideActionPerformed
        this.setState(JFrame.ICONIFIED);
    }//GEN-LAST:event_btnhideActionPerformed

    private void btncloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncloseActionPerformed
         int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to exit?", "Exit Confirmation", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0); // Completely shuts down the Java process
        }
    }//GEN-LAST:event_btncloseActionPerformed

    private void jinvenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jinvenActionPerformed
       jinventory invent = new jinventory(account);
      invent.setVisible(true);
       this.dispose();
    }//GEN-LAST:event_jinvenActionPerformed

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
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(jtransaction.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
      
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new jtransaction().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnclose;
    public javax.swing.JButton btnhide;
    public javax.swing.JLabel jLabel1;
    public javax.swing.JLabel jLabel2;
    public javax.swing.JPanel jPanel1;
    public javax.swing.JPanel jPanel2;
    public javax.swing.JPanel jPanel3;
    public javax.swing.JPanel jPanel4;
    public javax.swing.JPanel jPanel5;
    public javax.swing.JPanel jPanel6;
    public javax.swing.JScrollPane jScrollPane1;
    public javax.swing.JScrollPane jScrollPane2;
    public javax.swing.JScrollPane jScrollPane3;
    public javax.swing.JTabbedPane jTabbedPane1;
    public javax.swing.JLabel jaccount;
    public javax.swing.JButton jdash;
    public javax.swing.JButton jexit;
    public javax.swing.JButton jinven;
    public javax.swing.JButton jtrans;
    public javax.swing.JLabel lblclock;
    public javax.swing.JTable tAvailable;
    public javax.swing.JTable tBorrowed;
    public javax.swing.JTable tLogRecords;
    // End of variables declaration//GEN-END:variables
    }
