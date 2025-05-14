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
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableRowSorter;

/**
 *
 * @author user
 */
public class jadmin extends javax.swing.JFrame {

    private String account; // Store the received data
    private TableRowSorter<DefaultTableModel> rowSorter;
    private static int mouseX, mouseY;  
    
    public jadmin() {
        initComponents();
        this.account = "Guest"; // Default value
        
        jaccount.setText("User: " + account);
        setLocationRelativeTo(null);
        setLabelIcon();
        populateTable();
        setButtonDesign();
         updateClock();
          
         URL imageUrl = getClass().getClassLoader().getResource("plmun_logo.png");
        if (imageUrl != null) {
            ImageIcon img = new ImageIcon(imageUrl);
            setIconImage(img.getImage());
        } else {
            System.out.println("Image not found! Check the path.");
        }

    }
    
    public jadmin(String account) {
        initComponents();
        this.account = account;
        
        jaccount.setText("User: " + account);
        setLocationRelativeTo(null);
        setLabelIcon();
       populateTable();
        setButtonDesign();
         updateClock();
          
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
                System.out.println("Database Connected!");
            } catch (ClassNotFoundException e) {
                System.out.println("MySQL JDBC Driver Not Found!");
            } catch (SQLException e) {
                System.out.println("Connection Failed!");
            }
            return conn;
        }
    }
    
   


    public void populateTable() {
    DefaultTableModel model = new DefaultTableModel();
    model.setDataVector(new Object[][] {}, new Object[] {
        "👁", "FULL NAME", "COURSE", "USERNAME", "PASSWORD", "UPDATE", "DELETE"
    });

    try (Connection conn = jinventory.DatabaseConnection.connectDB()) {
        if (conn == null) {
            JOptionPane.showMessageDialog(null, "Database Connection Failed!");
            return;
        }

        // Query to fetch data from users_acc
        String query = "SELECT lname, sname, mi, sx, course, user, pass FROM users_acc";
        PreparedStatement stmt = conn.prepareStatement(query);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            String lname = rs.getString("lname");
            String sname = rs.getString("sname");
            String mi = rs.getString("mi");
            String suffix = rs.getString("sx");
            String course = rs.getString("course");
            String user = rs.getString("user");
            String pass = rs.getString("pass");

            // Format name: Lastname, Firstname MI Suffix (if not blank)
            String fullName = lname + ", " + sname + " " + mi;
            if (suffix != null && !suffix.trim().isEmpty()) {
                fullName += " " + suffix;
            }

            model.addRow(new Object[] {
                "👁",                       // View button
                fullName.trim(),            // FULL NAME
                course,                     // COURSE
                user,                       // USERNAME
                pass,                       // PASSWORD
                "Update",                   // UPDATE button
                "Delete"                    // DELETE button
            });
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error fetching data from database: " + e.getMessage());
        e.printStackTrace();
    }

    tblclients.setModel(model);
    tblclients.setAutoCreateRowSorter(true);
    rowSorter = new TableRowSorter<>(model);
    tblclients.setRowSorter(rowSorter);

    int viewColumnIndex = 0;
    int updateColumnIndex = 5;
    int deleteColumnIndex = 6;

    // Set custom renderers and editors
    tblclients.getColumnModel().getColumn(viewColumnIndex).setCellRenderer(new ButtonRenderer());
    tblclients.getColumnModel().getColumn(viewColumnIndex).setCellEditor(new ButtonEditor(new JCheckBox(), "👁", tblclients, this));

    tblclients.getColumnModel().getColumn(updateColumnIndex).setCellRenderer(new ButtonRenderer());
    tblclients.getColumnModel().getColumn(updateColumnIndex).setCellEditor(new ButtonEditor(new JCheckBox(), "Update", tblclients, this));

    tblclients.getColumnModel().getColumn(deleteColumnIndex).setCellRenderer(new ButtonRenderer());
    tblclients.getColumnModel().getColumn(deleteColumnIndex).setCellEditor(new ButtonEditor(new JCheckBox(), "Delete", tblclients, this));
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
    private final jadmin parent; // Reference to the parent object (jinventory)

    public ButtonEditor(JCheckBox checkBox, String actionType, JTable table, jadmin parent) {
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
            int selectedRow = table.getSelectedRow();

            if (selectedRow != -1) {
                String fullName = table.getValueAt(selectedRow, 1).toString(); // FULL NAME
                String course = table.getValueAt(selectedRow, 2).toString();   // COURSE
                String username = table.getValueAt(selectedRow, 3).toString(); // USERNAME
                String password = table.getValueAt(selectedRow, 4).toString(); // PASSWORD

                switch (actionType) {
                    case "👁" -> {
                        txtname.setText(fullName);
                        txtcourse.setText(course);
                        txtuser.setText(username);
                        txtpass.setText(password);
                    }
                    case "Update" -> {
                        // Handle update action, this could open a new form or edit directly
                        // For example: open an edit form here or allow inline editing
                    }
                    case "Delete" -> {
                        int confirm = JOptionPane.showConfirmDialog(button, "Are you sure you want to delete this client?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
                        if (confirm == JOptionPane.YES_OPTION) {
                            try (Connection conn = jinventory.DatabaseConnection.connectDB()) {
                                if (conn == null) {
                                    JOptionPane.showMessageDialog(null, "Database Connection Failed!", "Error", JOptionPane.ERROR_MESSAGE);
                                    return label;
                                }

                                String deleteQuery = "DELETE FROM users_acc WHERE user = ?";
                                try (PreparedStatement deleteStmt = conn.prepareStatement(deleteQuery)) {
                                    deleteStmt.setString(1, username);
                                    int rowsDeleted = deleteStmt.executeUpdate();

                                    if (rowsDeleted > 0) {
                                        JOptionPane.showMessageDialog(null, "Client deleted successfully!");

                                        if (parent != null) {
                                            parent.populateTable(); // Refresh table after deletion
                                        }
                                    } else {
                                        JOptionPane.showMessageDialog(null, "Failed to delete client!", "Error", JOptionPane.ERROR_MESSAGE);
                                    }
                                }
                            } catch (SQLException e) {
                                JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                            }
                        }
                    }
                    default -> {
                    }
                }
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
        jPanel4 = new javax.swing.JPanel();
        jSeparator1 = new javax.swing.JSeparator();
        jPanel9 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel3 = new javax.swing.JLabel();
        lblcourse = new javax.swing.JLabel();
        lbluser = new javax.swing.JLabel();
        lblpass = new javax.swing.JLabel();
        lblname = new javax.swing.JLabel();
        btnlock = new javax.swing.JButton();
        btnchange = new javax.swing.JButton();
        txtuser = new javax.swing.JTextField();
        txtname = new javax.swing.JTextField();
        txtcourse = new javax.swing.JTextField();
        txtpass = new javax.swing.JTextField();
        jPanel10 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblclients = new javax.swing.JTable();
        btnhide = new javax.swing.JButton();
        btnclose = new javax.swing.JButton();
        jaccount = new javax.swing.JLabel();
        lblclock = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jlogo = new javax.swing.JLabel();
        jdash = new javax.swing.JButton();
        jinven = new javax.swing.JButton();
        jtrans = new javax.swing.JButton();
        jexit = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LibInven");
        setBackground(new java.awt.Color(51, 204, 0));
        setUndecorated(true);
        setResizable(false);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jPanel3.setBackground(new java.awt.Color(0, 102, 0));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setAutoscrolls(true);

        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jPanel9.setBackground(new java.awt.Color(0, 102, 0));

        jPanel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));

        jLabel3.setFont(new java.awt.Font("Courier New", 3, 24)); // NOI18N
        jLabel3.setText("I N F O R M A T I O N ");

        lblcourse.setFont(new java.awt.Font("Courier New", 1, 18)); // NOI18N
        lblcourse.setText("COURSE:");

        lbluser.setFont(new java.awt.Font("Courier New", 1, 18)); // NOI18N
        lbluser.setText("USERNAME:");

        lblpass.setFont(new java.awt.Font("Courier New", 1, 18)); // NOI18N
        lblpass.setText("PASSWORD:");

        lblname.setFont(new java.awt.Font("Courier New", 1, 18)); // NOI18N
        lblname.setText("NAME:");

        btnlock.setFont(new java.awt.Font("Courier New", 1, 12)); // NOI18N
        btnlock.setText("LOCK ACCOUNT");

        btnchange.setFont(new java.awt.Font("Courier New", 1, 12)); // NOI18N
        btnchange.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnchange.setLabel("CHANGE PASSWORD"); // NOI18N

        txtuser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtuserActionPerformed(evt);
            }
        });

        txtname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtnameActionPerformed(evt);
            }
        });

        txtcourse.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcourseActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator2)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(lblcourse)
                            .addComponent(lblpass)
                            .addComponent(lbluser))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblname)
                                    .addGroup(jPanel5Layout.createSequentialGroup()
                                        .addGap(17, 17, 17)
                                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(txtuser, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtcourse, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtname, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel5Layout.createSequentialGroup()
                                .addGap(17, 17, 17)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtpass, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel5Layout.createSequentialGroup()
                                        .addComponent(btnchange)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(btnlock, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(52, 52, 52))))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addGap(15, 15, 15)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, Short.MAX_VALUE)
                .addComponent(lblname)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtname, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(lblcourse)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtcourse, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17)
                .addComponent(lbluser)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtuser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblpass)
                .addGap(4, 4, 4)
                .addComponent(txtpass, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnchange, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnlock, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22))
        );

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                .addContainerGap(19, Short.MAX_VALUE)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );

        jPanel10.setBackground(new java.awt.Color(0, 102, 0));

        tblclients.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tblclients.setFont(new java.awt.Font("Courier New", 0, 12)); // NOI18N
        tblclients.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblclients.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        tblclients.setRowMargin(5);
        tblclients.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(tblclients);
        if (tblclients.getColumnModel().getColumnCount() > 0) {
            tblclients.getColumnModel().getColumn(0).setResizable(false);
            tblclients.getColumnModel().getColumn(1).setResizable(false);
            tblclients.getColumnModel().getColumn(2).setResizable(false);
        }

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 695, Short.MAX_VALUE)
                .addContainerGap(20, Short.MAX_VALUE))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 491, Short.MAX_VALUE)
                .addGap(14, 14, 14))
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(15, Short.MAX_VALUE))
        );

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
        jLabel2.setText("A D M I N");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jaccount)
                            .addComponent(lblclock))
                        .addGap(374, 374, 374)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnhide, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(btnclose, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnhide, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnclose, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jaccount)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblclock)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jlogo.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        jlogo.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jlogo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jlogoMouseClicked(evt);
            }
        });

        jdash.setText("DASHBOARD");
        jdash.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jdash.setFocusable(false);
        jdash.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jdashActionPerformed(evt);
            }
        });

        jinven.setText("INVENTORY");
        jinven.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jinven.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jinvenActionPerformed(evt);
            }
        });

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
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jlogo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 4, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jdash, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jinven, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jtrans, javax.swing.GroupLayout.DEFAULT_SIZE, 172, Short.MAX_VALUE)
                            .addComponent(jexit, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(19, 19, 19))))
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

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        getAccessibleContext().setAccessibleName("admin");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jexitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jexitActionPerformed
                jlogin login = new jlogin();
                login.setVisible(true);
                this.dispose();
 
    }//GEN-LAST:event_jexitActionPerformed

    private void jinvenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jinvenActionPerformed
                jinventory inven = new jinventory(account);
                inven.setVisible(true);
                this.dispose();
    }//GEN-LAST:event_jinvenActionPerformed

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
        jtransaction transac = new jtransaction(account);
        transac.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jtransActionPerformed

    private void jlogoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jlogoMouseClicked
    
    }//GEN-LAST:event_jlogoMouseClicked

    private void jdashActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jdashActionPerformed
     jadmin.this.setVisible(false);
        jdashboard dashboard = new jdashboard(account);
    dashboard.setVisible(true);
    jadmin.this.setVisible(false);
    
    jadmin.this.dispose(); // <- ensures you're calling dispose on the correct frame

    }//GEN-LAST:event_jdashActionPerformed

    private void txtcourseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcourseActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtcourseActionPerformed

    private void txtuserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtuserActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtuserActionPerformed

    private void txtnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtnameActionPerformed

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
            java.util.logging.Logger.getLogger(jadmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new jadmin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnchange;
    public javax.swing.JButton btnclose;
    public javax.swing.JButton btnhide;
    public javax.swing.JButton btnlock;
    public javax.swing.JLabel jLabel2;
    public javax.swing.JLabel jLabel3;
    public javax.swing.JPanel jPanel1;
    public javax.swing.JPanel jPanel10;
    public javax.swing.JPanel jPanel2;
    public javax.swing.JPanel jPanel3;
    public javax.swing.JPanel jPanel4;
    public javax.swing.JPanel jPanel5;
    public javax.swing.JPanel jPanel9;
    public javax.swing.JScrollPane jScrollPane1;
    public javax.swing.JSeparator jSeparator1;
    public javax.swing.JSeparator jSeparator2;
    public javax.swing.JLabel jaccount;
    public javax.swing.JButton jdash;
    public javax.swing.JButton jexit;
    public javax.swing.JButton jinven;
    public javax.swing.JLabel jlogo;
    public javax.swing.JButton jtrans;
    public javax.swing.JLabel lblclock;
    public javax.swing.JLabel lblcourse;
    public javax.swing.JLabel lblname;
    public javax.swing.JLabel lblpass;
    public javax.swing.JLabel lbluser;
    public javax.swing.JTable tblclients;
    public javax.swing.JTextField txtcourse;
    public javax.swing.JTextField txtname;
    public javax.swing.JTextField txtpass;
    public javax.swing.JTextField txtuser;
    // End of variables declaration//GEN-END:variables
}
