/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.inventory.libinventory;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableRowSorter;
/**
 *
 * @author user
 */
public class jinventory extends javax.swing.JFrame {
    private final String account;
    private TableRowSorter<DefaultTableModel> rowSorter;
    private static int mouseX, mouseY; // Store mouse position
    /**
     * Creates new form jdashboard
     */
    public jinventory(){
        this.account = "Guest";
        initComponents();
        setLocationRelativeTo(null);
        setLocationRelativeTo(null);
        setLabelIcon();
        populateTable(); // Populate initial table data
        setButtonDesign();
        updateClock();
        
        jaccount.setText("User: " + account);
       
        // Add Listener to Update Pie Chart When Table Changes
         URL imageUrl = getClass().getClassLoader().getResource("plmun_logo.png");
        if (imageUrl != null) {
            ImageIcon img = new ImageIcon(imageUrl);
            setIconImage(img.getImage());
        } else {
            System.out.println("Image not found! Check the path.");
        }
        
        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
        @Override
        public void insertUpdate(DocumentEvent e) {
            filterTable();
        }

        @Override
        public void removeUpdate(DocumentEvent e) {
            filterTable();
        }

        @Override
        public void changedUpdate(DocumentEvent e) {
            filterTable();
        }
        });
        
         // Add mouse listener to make jpanel_form draggable
        jPanel3.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                mouseX = e.getX();
                mouseY = e.getY();
            }
        });

        jPanel3.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                // Get the parent JFrame
                JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(jPanel3);
                if (frame != null) { // Ensure frame exists
                    int x = frame.getLocation().x + e.getX() - mouseX;
                    int y = frame.getLocation().y + e.getY() - mouseY;
                    frame.setLocation(x, y);
                }
            }
        });
    }
    public jinventory(String account) {
        this.account = account;
        initComponents();
        setLocationRelativeTo(null);
        setLabelIcon();
        populateTable(); // Populate initial table data
        setButtonDesign();
         updateClock();
        jaccount.setText("User: " + account);
        // Add Listener to Update Pie Chart When Table Changes

         URL imageUrl = getClass().getClassLoader().getResource("plmun_logo.png");
        if (imageUrl != null) {
            ImageIcon img = new ImageIcon(imageUrl);
            setIconImage(img.getImage());
        } else {
            System.out.println("Image not found! Check the path.");
        }
        
        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
        @Override
        public void insertUpdate(DocumentEvent e) {
            filterTable();
        }

        @Override
        public void removeUpdate(DocumentEvent e) {
            filterTable();
        }

        @Override
        public void changedUpdate(DocumentEvent e) {
            filterTable();
        }
        });
        
        // Add mouse listener to make jpanel_form draggable
        jPanel3.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                mouseX = e.getX();
                mouseY = e.getY();
            }
        });

        jPanel3.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                // Get the parent JFrame
                JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(jPanel3);
                if (frame != null) { // Ensure frame exists
                    int x = frame.getLocation().x + e.getX() - mouseX;
                    int y = frame.getLocation().y + e.getY() - mouseY;
                    frame.setLocation(x, y);
                }
            }
        });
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
        URL imageUrl = getClass().getClassLoader().getResource("plmun_logo.png");
        URL imageUrlc = getClass().getClassLoader().getResource("btnhide.png");
          URL imageUrlh = getClass().getClassLoader().getResource("btnclose.png");
        if (imageUrl != null) {
            ImageIcon originalIcon = new ImageIcon(imageUrl);
            ImageIcon originalIconc = new ImageIcon(imageUrlc);
            ImageIcon originalIconh = new ImageIcon(imageUrlh);
            // Scale the image to fit JLabel
            int labelWidth = jlogo.getWidth();
            int labelHeight = jlogo.getHeight();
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
                jlogo.setIcon(scaledIcon);
                 btnhide.setIcon(scaledIconc);
                btnclose.setIcon(scaledIconh);
            }
        } else {
            System.out.println("Error: Image not found!");
        }
    }

    private void filterTable() {
        String searchText = txtSearch.getText().trim();

        if (searchText.isEmpty()) {
            rowSorter.setRowFilter(null); // Show all rows when search is empty
        } else {
            rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + searchText)); 
        }
    }



   public void populateTable() {
    DefaultTableModel model = new DefaultTableModel();
    model.setDataVector(new Object[][] {}, new Object[] {
        "SERIAL NUMBER", "FULL DESCRIPTION", "CATEGORIES", "ACQUISITION DATE", 
        "QUANTITY", "REMARKS", "STUDENT NUMBER", "UPDATE", "DELETE"
    });

    try (Connection conn = DatabaseConnection.connectDB()) {
        if (conn == null) {
            JOptionPane.showMessageDialog(null, "Database Connection Failed!");
            return;
        }

        // Query to fetch data from tblbooks
        String query = "SELECT sn, fd, cat, ad, qt, rm, snum FROM tblbooks";
        PreparedStatement stmt = conn.prepareStatement(query);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("sn"), rs.getString("fd"), rs.getString("cat"), rs.getString("ad"),
                rs.getInt("qt"), rs.getString("rm"), rs.getString("snum"), "Update", "Delete"
            });
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error fetching data from database: " + e.getMessage());
        e.printStackTrace(); // Print stack trace for debugging
    }

    tbldata.setModel(model);

    // Enable sorting
    tbldata.setAutoCreateRowSorter(true);
    rowSorter = new TableRowSorter<>(model);
    tbldata.setRowSorter(rowSorter);

    // Use column indices instead of column names
    int updateColumnIndex = 7; // "UPDATE" is at index 7
    int deleteColumnIndex = 8; // "DELETE" is at index 8

    tbldata.getColumnModel().getColumn(updateColumnIndex).setCellRenderer(new ButtonRenderer());
    tbldata.getColumnModel().getColumn(updateColumnIndex).setCellEditor(new ButtonEditor(new JCheckBox(), "Update", tbldata, this));

    tbldata.getColumnModel().getColumn(deleteColumnIndex).setCellRenderer(new ButtonRenderer());
    tbldata.getColumnModel().getColumn(deleteColumnIndex).setCellEditor(new ButtonEditor(new JCheckBox(), "Delete", tbldata, this));
}



class ButtonRenderer extends JButton implements TableCellRenderer {
    public ButtonRenderer() {
        setOpaque(true);
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        setText((value == null) ? "" : value.toString());
        return this;
    }
}

    class ButtonEditor extends DefaultCellEditor {
        protected JButton button;
        private String label;
        private boolean isPushed;
        private final String actionType;
        private final JTable table;  // Reference to JTable
        private final jinventory parent; // Reference to the parent object (jinventory)

        public ButtonEditor(JCheckBox checkBox, String actionType, JTable table, jinventory parent) {
            super(checkBox);
            this.actionType = actionType;
            this.table = table;
            this.parent = parent; // Store the parent reference (jinventory instance)
            button = new JButton(actionType);
            button.setOpaque(true);
            button.addActionListener(e -> fireEditingStopped());
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            label = (value == null) ? "" : value.toString();
            button.setText(label);
            isPushed = true;
            return button;
        }

    @Override
    public Object getCellEditorValue() {
        if (isPushed) {
            int selectedRow = table.getSelectedRow(); // Get selected row

            if (selectedRow != -1) { // Ensure row is selected
                String sn = table.getValueAt(selectedRow, 0).toString();
                String fd = table.getValueAt(selectedRow, 1).toString();
                String cat = table.getValueAt(selectedRow, 2).toString();
                String ad = table.getValueAt(selectedRow, 3).toString();
                String qt = table.getValueAt(selectedRow, 4).toString();
                String rm = table.getValueAt(selectedRow, 5).toString();
                String snum = table.getValueAt(selectedRow, 6).toString();

                if (actionType.equals("Update")) {
                    if (parent instanceof jinventory) {
                        jadditem additem = new jadditem("UPDATE ITEM FORM", sn, fd, cat, ad, qt, rm, snum, parent);
                        additem.setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog(null, "⚠️ Parent reference is invalid or null!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else if (actionType.equals("Delete")) {
                    int confirm = JOptionPane.showConfirmDialog(button, "Are you sure you want to delete this item?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);

                    if (confirm == JOptionPane.YES_OPTION) {
                        try (Connection conn = DatabaseConnection.connectDB()) {
                            if (conn == null) {
                                JOptionPane.showMessageDialog(null, "Database Connection Failed!", "Error", JOptionPane.ERROR_MESSAGE);
                                return label;
                            }

                            String deleteQuery = "DELETE FROM tblbooks WHERE sn = ?";
                            try (PreparedStatement deleteStmt = conn.prepareStatement(deleteQuery)) {
                                deleteStmt.setString(1, sn);
                                int rowsDeleted = deleteStmt.executeUpdate();

                                if (rowsDeleted > 0) {
                                    JOptionPane.showMessageDialog(null, "Item deleted successfully!");

                                    if (parent instanceof jinventory) {
                                        ((jinventory) parent).populateTable(); // Refresh table
                                    }
                                } else {
                                    JOptionPane.showMessageDialog(null, "Failed to delete item!", "Error", JOptionPane.ERROR_MESSAGE);
                                }
                            }
                        } catch (SQLException e) {
                            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                        }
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

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jlogo = new javax.swing.JLabel();
        jdash = new javax.swing.JButton();
        jinven = new javax.swing.JButton();
        jtrans = new javax.swing.JButton();
        jexit = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jaccount = new javax.swing.JLabel();
        lblclock = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnhide = new javax.swing.JButton();
        btnclose = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbldata = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        btnadd = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LibInven");
        setBackground(new java.awt.Color(51, 204, 0));
        setUndecorated(true);
        setPreferredSize(new java.awt.Dimension(1132, 659));
        setResizable(false);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel2.setPreferredSize(new java.awt.Dimension(1132, 659));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jlogo.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        jlogo.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);

        jdash.setText("DASHBOARD");
        jdash.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jdash.setFocusPainted(false);
        jdash.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jdashActionPerformed(evt);
            }
        });

        jinven.setText("INVENTORY");
        jinven.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jinven.setEnabled(false);
        jinven.setFocusable(false);
        jinven.setSelected(true);

        jtrans.setText("TRANSACTION");
        jtrans.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jtrans.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtransActionPerformed(evt);
            }
        });

        jexit.setText("EXIT");
        jexit.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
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
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jdash, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jinven, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jtrans, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jexit, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(19, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jlogo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jlogo, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(jdash, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37)
                .addComponent(jinven, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37)
                .addComponent(jtrans, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37)
                .addComponent(jexit, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(0, 102, 0));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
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
        jLabel2.setText("I N V E N T O R Y");

        btnhide.setToolTipText("");
        btnhide.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btnhide.setFocusable(false);
        btnhide.setMargin(new java.awt.Insets(5, 5, 5, 5));
        btnhide.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnhideActionPerformed(evt);
            }
        });

        btnclose.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btnclose.setFocusable(false);
        btnclose.setMargin(new java.awt.Insets(5, 5, 5, 5));
        btnclose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncloseActionPerformed(evt);
            }
        });

        jPanel4.setBackground(new java.awt.Color(0, 92, 38));
        jPanel4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));

        jScrollPane1.setBackground(new java.awt.Color(255, 102, 102));
        jScrollPane1.setPreferredSize(new java.awt.Dimension(452, 420));

        tbldata.setFont(new java.awt.Font("Courier New", 0, 12)); // NOI18N
        tbldata.setModel(new javax.swing.table.DefaultTableModel(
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
        tbldata.setRowMargin(5);
        jScrollPane1.setViewportView(tbldata);

        jLabel3.setFont(new java.awt.Font("Courier New", 3, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Search:");

        txtSearch.setFont(new java.awt.Font("Courier New", 0, 14)); // NOI18N
        txtSearch.setToolTipText("Search Here");

        btnadd.setBackground(new java.awt.Color(255, 255, 0));
        btnadd.setFont(new java.awt.Font("Courier New", 3, 14)); // NOI18N
        btnadd.setText("ADD ITEM");
        btnadd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnaddActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 337, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnadd, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 829, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(39, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnadd))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 461, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(lblclock)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jaccount)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel2)
                                .addGap(297, 297, 297)
                                .addComponent(btnhide, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, 0)
                        .addComponent(btnclose, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnhide, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnclose, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(14, 14, 14)
                                .addComponent(jLabel2))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jaccount)
                                .addGap(6, 6, 6)
                                .addComponent(lblclock)))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, 907, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(0, 0, 0))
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
               // = account;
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

    private void jtransActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtransActionPerformed
       jtransaction transac = new jtransaction();
        transac.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jtransActionPerformed

    private void btnaddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnaddActionPerformed
        String sbtring = jaccount.getText().replace("User: ", "");
        System.out.println(sbtring);
        String update = "ADD ITEM FORM";
        jadditem additem = new jadditem(sbtring, update, this);
        additem.setVisible(true);
        
    }//GEN-LAST:event_btnaddActionPerformed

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
            java.util.logging.Logger.getLogger(jinventory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new jinventory().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnadd;
    public javax.swing.JButton btnclose;
    public javax.swing.JButton btnhide;
    public javax.swing.JLabel jLabel2;
    public javax.swing.JLabel jLabel3;
    public javax.swing.JPanel jPanel1;
    public javax.swing.JPanel jPanel2;
    public javax.swing.JPanel jPanel3;
    public javax.swing.JPanel jPanel4;
    public javax.swing.JScrollPane jScrollPane1;
    public javax.swing.JLabel jaccount;
    public javax.swing.JButton jdash;
    public javax.swing.JButton jexit;
    public javax.swing.JButton jinven;
    public javax.swing.JLabel jlogo;
    public javax.swing.JButton jtrans;
    public javax.swing.JLabel lblclock;
    public javax.swing.JTable tbldata;
    public javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
