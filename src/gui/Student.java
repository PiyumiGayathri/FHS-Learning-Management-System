/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package gui;

import static gui.Home.log1;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRTableModelDataSource;
import net.sf.jasperreports.view.JasperViewer;
import source.MySQL;

/**
 *
 * @author Piumi
 */
public class Student extends javax.swing.JPanel {

    /**
     * Creates new form Student
     */
    private HashMap<String, String> genderMap = new HashMap<>();
    private HashMap<String, String> gradeMap = new HashMap<>();
    private HashMap<String, String> classMap = new HashMap<>();
    private HashMap<String, String> houseMap = new HashMap<>();
    private HashMap<String, String> cityMap = new HashMap<>();

    private StudentManagement studentManagement;

    public Student(StudentManagement studentManagement) {
        initComponents();
        loadStudents();
        loadCity();
        loadGender();
        loadGrade();
        loadClass();
        loadHouse();
        this.studentManagement = studentManagement;
    }

    private String query = "SELECT * FROM `student` INNER JOIN `gender` ON `student`.`gender_id`=`gender`.`id` "
            + "INNER JOIN `city` ON `student`.`city_id`=`city`.`id` INNER JOIN "
            + "`house` ON `student`.`house_id`=`house`.`id` INNER JOIN"
            + "`grade_has_class` ON `student`.`grade_has_class_id`=`grade_has_class`.`id` INNER JOIN "
            + "`class` ON `grade_has_class`.`class_id`=`class`.`id` INNER JOIN"
            + "`grade` ON `grade_has_class`.`grade_id`=`grade`.`id` INNER JOIN"
            + "`category` ON `grade`.`category_id`=`category`.`id` INNER JOIN"
            + "`payment_status` ON `student`.`payment_status_id`=`payment_status`.`id`";

    public void loadStudents() {

        try {
            ResultSet rs = MySQL.execute(query + " ORDER BY `student`.`id` ASC");

            DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
            model.setRowCount(0);
            while (rs.next()) {
                Vector<String> v = new Vector<>();

                v.add(rs.getString("student.id"));
                v.add(rs.getString("fname"));
                v.add(rs.getString("lname"));
                v.add(rs.getString("dob"));
                v.add(rs.getString("gender"));
                v.add(rs.getString("grade"));
                v.add(rs.getString("class"));
                v.add(rs.getString("guardian_mobile"));
                v.add(rs.getString("guardian_lname"));
                v.add(rs.getString("house.name"));
                v.add(rs.getString("city.name"));
                v.add(rs.getString("address_line1") + " " + rs.getString("address_line2"));

                model.addRow(v);
                jTable2.setModel(model);
            }
        } catch (Exception e) {
            log1.warning(e.toString());
        }

    }

    private void loadGender() {
        ResultSet resultset = MySQL.execute("SELECT * FROM `gender`");
        Vector v = new Vector();
        v.add("Select");

        try {
            while (resultset.next()) {
                v.add(resultset.getString("gender"));
                genderMap.put(resultset.getString("gender"), resultset.getString("id"));
            }
        } catch (Exception e) {
            log1.warning(e.toString());
        }

        DefaultComboBoxModel model1 = new DefaultComboBoxModel(v);
        jComboBox5.setModel(model1);

    }

    private void loadGrade() {
        ResultSet resultset = MySQL.execute("SELECT `grade`,`id` FROM `grade`");
        Vector v = new Vector();
        v.add("Select");

        try {
            while (resultset.next()) {
                v.add(resultset.getString("grade"));
                gradeMap.put(resultset.getString("grade"), resultset.getString("id"));
            }
        } catch (Exception e) {
             log1.warning(e.toString());
        }

        DefaultComboBoxModel model1 = new DefaultComboBoxModel(v);
        jComboBox8.setModel(model1);
        jComboBox3.setModel(model1);

    }

    private void loadClass() {
        ResultSet resultset = MySQL.execute("SELECT * FROM `class`");
        Vector v = new Vector();
        v.add("Select");

        try {
            while (resultset.next()) {
                v.add(resultset.getString("class"));
                classMap.put(resultset.getString("class"), resultset.getString("id"));
            }
        } catch (Exception e) {
            log1.warning(e.toString());
        }

        DefaultComboBoxModel model1 = new DefaultComboBoxModel(v);
        jComboBox1.setModel(model1);
        jComboBox2.setModel(model1);

    }

    private void loadHouse() {
        ResultSet resultset = MySQL.execute("SELECT * FROM `house`");
        Vector v = new Vector();
        v.add("Select");

        try {
            while (resultset.next()) {
                v.add(resultset.getString("name"));
                houseMap.put(resultset.getString("name"), resultset.getString("id"));
            }
        } catch (Exception e) {
            log1.warning(e.toString());
        }

        DefaultComboBoxModel model1 = new DefaultComboBoxModel(v);
        jComboBox6.setModel(model1);

    }

    private void loadCity() {
        ResultSet resultset = MySQL.execute("SELECT * FROM `city`");
        Vector v = new Vector();
        v.add("Select");

        try {
            while (resultset.next()) {
                v.add(resultset.getString("name"));
                cityMap.put(resultset.getString("name"), resultset.getString("id"));
            }
        } catch (Exception e) {
             log1.warning(e.toString());
        }

        DefaultComboBoxModel model1 = new DefaultComboBoxModel(v);
        jComboBox7.setModel(model1);

    }

    private void reset() {
        jTextField8.setText("");
        jTextField9.setText("");
        jDateChooser1.setDate(null);
        jComboBox5.setSelectedIndex(0);
        jComboBox8.setSelectedIndex(0);
        jComboBox1.setSelectedIndex(0);
        jTextField12.setText("");
        jTextField11.setText("");
        jComboBox6.setSelectedIndex(0);
        jComboBox7.setSelectedIndex(0);
        jTextField13.setText("");
        jTextField14.setText("");
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jTextField8 = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        jTextField9 = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jTextField11 = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        jTextField12 = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        jComboBox5 = new javax.swing.JComboBox<>();
        jLabel21 = new javax.swing.JLabel();
        jComboBox6 = new javax.swing.JComboBox<>();
        jLabel22 = new javax.swing.JLabel();
        jComboBox7 = new javax.swing.JComboBox<>();
        jLabel23 = new javax.swing.JLabel();
        jTextField13 = new javax.swing.JTextField();
        jLabel24 = new javax.swing.JLabel();
        jTextField14 = new javax.swing.JTextField();
        jLabel25 = new javax.swing.JLabel();
        jComboBox8 = new javax.swing.JComboBox<>();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jComboBox3 = new javax.swing.JComboBox<>();
        jButton8 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();

        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 153, 153), 5));

        jLabel14.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        jLabel14.setText("Add / Update Student");

        jLabel15.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel15.setText("First Name");

        jTextField8.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N

        jLabel16.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel16.setText("Last Name");

        jTextField9.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N

        jLabel17.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel17.setText("Date Of Birth");

        jLabel18.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel18.setText("Guardian Name");

        jTextField11.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N

        jLabel19.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel19.setText("Guardian Mobile");

        jTextField12.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N

        jLabel20.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel20.setText("Gender");

        jComboBox5.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jComboBox5.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel21.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel21.setText("House");

        jComboBox6.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jComboBox6.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel22.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel22.setText("City");

        jComboBox7.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jComboBox7.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBox7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox7ActionPerformed(evt);
            }
        });

        jLabel23.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel23.setText("Address Line 1");

        jTextField13.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N

        jLabel24.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel24.setText("Address Line 2");

        jTextField14.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N

        jLabel25.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel25.setText("Grade");

        jComboBox8.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jComboBox8.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jButton5.setBackground(new java.awt.Color(45, 118, 118));
        jButton5.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jButton5.setText("Add Student");
        jButton5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton5.setOpaque(true);
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton6.setBackground(new java.awt.Color(45, 118, 118));
        jButton6.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jButton6.setText("Update Student");
        jButton6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton6.setEnabled(false);
        jButton6.setOpaque(true);
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jButton7.setBackground(new java.awt.Color(45, 118, 118));
        jButton7.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jButton7.setText("Print Student ID");
        jButton7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton7.setEnabled(false);
        jButton7.setOpaque(true);
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel1.setText("Class");

        jComboBox1.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jDateChooser1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel21)
                                    .addComponent(jComboBox6, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(29, 29, 29)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jComboBox7, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel22)))
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel15)
                                        .addComponent(jTextField8, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(26, 26, 26)
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel16)
                                        .addComponent(jTextField9, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(jLabel25)
                                        .addComponent(jComboBox8, 0, 146, Short.MAX_VALUE))
                                    .addGap(29, 29, 29)
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel1)
                                        .addComponent(jComboBox1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                        .addGap(36, 36, 36)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel17)
                            .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel23)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jTextField13, javax.swing.GroupLayout.DEFAULT_SIZE, 157, Short.MAX_VALUE)
                                .addComponent(jLabel19, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jTextField12)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 38, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel18)
                            .addComponent(jTextField11, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel20)
                            .addComponent(jComboBox5, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField14, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel24))
                        .addGap(78, 78, 78)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel14)
                        .addGap(30, 30, 30)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel15)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextField8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel16)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextField9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jButton5))
                        .addGap(36, 36, 36)
                        .addComponent(jButton6)
                        .addGap(35, 35, 35)
                        .addComponent(jButton7))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(53, 53, 53)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel20)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jComboBox5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel18)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextField11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel24)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextField14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel25)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jComboBox8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel1)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel17)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(jLabel19)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jTextField12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel21)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jComboBox6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel22)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jComboBox7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel23)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jTextField13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))))
                .addContainerGap(18, Short.MAX_VALUE))
        );

        jTable2.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "First Name ", "Last Name ", "Date of Birth", "Gender", "Grade", "Class", "Guardian Mobile", "Guardian Name  ", "House", "City", "Address "
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable2MouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTable2);
        if (jTable2.getColumnModel().getColumnCount() > 0) {
            jTable2.getColumnModel().getColumn(0).setResizable(false);
            jTable2.getColumnModel().getColumn(0).setPreferredWidth(30);
            jTable2.getColumnModel().getColumn(1).setResizable(false);
            jTable2.getColumnModel().getColumn(1).setPreferredWidth(50);
            jTable2.getColumnModel().getColumn(2).setResizable(false);
            jTable2.getColumnModel().getColumn(2).setPreferredWidth(50);
            jTable2.getColumnModel().getColumn(3).setResizable(false);
            jTable2.getColumnModel().getColumn(3).setPreferredWidth(50);
            jTable2.getColumnModel().getColumn(4).setResizable(false);
            jTable2.getColumnModel().getColumn(4).setPreferredWidth(30);
            jTable2.getColumnModel().getColumn(5).setResizable(false);
            jTable2.getColumnModel().getColumn(5).setPreferredWidth(20);
            jTable2.getColumnModel().getColumn(6).setResizable(false);
            jTable2.getColumnModel().getColumn(6).setPreferredWidth(20);
            jTable2.getColumnModel().getColumn(7).setResizable(false);
            jTable2.getColumnModel().getColumn(7).setPreferredWidth(60);
            jTable2.getColumnModel().getColumn(8).setResizable(false);
            jTable2.getColumnModel().getColumn(8).setPreferredWidth(60);
            jTable2.getColumnModel().getColumn(9).setResizable(false);
            jTable2.getColumnModel().getColumn(9).setPreferredWidth(50);
            jTable2.getColumnModel().getColumn(10).setResizable(false);
            jTable2.getColumnModel().getColumn(10).setPreferredWidth(50);
            jTable2.getColumnModel().getColumn(11).setResizable(false);
            jTable2.getColumnModel().getColumn(11).setPreferredWidth(60);
        }

        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 153, 153), 5));

        jLabel3.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jLabel3.setText("Student ID");

        jTextField1.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N

        jLabel4.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jLabel4.setText("Grade");

        jButton1.setBackground(new java.awt.Color(45, 118, 118));
        jButton1.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jButton1.setText("Search Student");
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.setOpaque(true);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jLabel2.setText("Class");

        jComboBox2.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jComboBox3.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jComboBox3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel3)
                .addGap(34, 34, 34)
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addComponent(jLabel4)
                .addGap(33, 33, 33)
                .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41)
                .addComponent(jLabel2)
                .addGap(33, 33, 33)
                .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(56, 56, 56)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(29, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(jButton1)
                    .addComponent(jLabel2)
                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(31, 31, 31))
        );

        jButton8.setBackground(new java.awt.Color(45, 118, 118));
        jButton8.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jButton8.setText("Print Student List");
        jButton8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton8.setOpaque(true);
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/close.png"))); // NOI18N
        jLabel5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel5MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 1093, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(48, 48, 48)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel5)))
                .addContainerGap(41, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(7, 7, 7)
                        .addComponent(jLabel5))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(31, 31, 31)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(jButton8)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(28, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBox7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox7ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        String fname = jTextField8.getText();
        String lname = jTextField9.getText();
        Date dob = jDateChooser1.getDate();
        String gender = String.valueOf(jComboBox5.getSelectedItem());
        String grade = String.valueOf(jComboBox8.getSelectedItem());
        String className = String.valueOf(jComboBox1.getSelectedItem());
        String Guardian_mobile = jTextField12.getText();
        String guardian_name = jTextField11.getText();
        String house = String.valueOf(jComboBox6.getSelectedItem());
        String city = String.valueOf(jComboBox7.getSelectedItem());
        String address_line1 = jTextField13.getText();
        String address_line2 = jTextField14.getText();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd ");

        if (fname.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter the First Name", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (lname.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter the Last Name", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (dob == null) {
            JOptionPane.showMessageDialog(this, "Please Enter Date of Birth", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (gender.equals("Select")) {
            JOptionPane.showMessageDialog(this, "Please Select Gender", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (grade.equals("Select")) {
            JOptionPane.showMessageDialog(this, "Please Select Grade", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (className.equals("Select")) {
            JOptionPane.showMessageDialog(this, "Please Select Class", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (Guardian_mobile.matches("^07[0|1|2|4|5|6|7|8][0-9]{8}$")) {
            JOptionPane.showMessageDialog(this, "THe Entered Mobile is not Accepted", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (guardian_name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter the Guardian Name", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (house.equals("Select")) {
            JOptionPane.showMessageDialog(this, "Please Select Student's House", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (city.equals("Select")) {
            JOptionPane.showMessageDialog(this, "Please Select a City", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (address_line1.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter the Address Line 1", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (address_line2.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter the Address Line 2", "Warning", JOptionPane.WARNING_MESSAGE);
        } else {
            String fee_id = "5";

            try {
                ResultSet resultSet1 = MySQL.execute("SELECT `id` AS `gc_id` FROM `grade_has_class` WHERE `grade_id`='" + gradeMap.get(grade) + "' AND `class_id`='" + classMap.get(className) + "'");
                resultSet1.next();
                String grade_has_class_id = resultSet1.getString(String.valueOf("gc_id"));

                ResultSet resultSet2 = MySQL.execute("SELECT * FROM `payment_status` WHERE `name`='not_payed'");
                resultSet2.next();
                String payment_status_id = resultSet2.getString(String.valueOf("id"));

                MySQL.execute("INSERT INTO `student` "
                        + "(`grade_has_class_id`,`fname`,`lname`,`dob`,`guardian_lname`,`guardian_mobile`,`gender_id`,`house_id`,`city_id`,`address_line1`,`address_line2`,`payment_status_id`,`fee_id`)"
                        + "VALUES "
                        + "('" + grade_has_class_id + "','" + fname + "','" + lname + "','" + sdf.format(dob) + "','" + guardian_name + "','" + Guardian_mobile + "','" + genderMap.get(gender) + "',"
                        + "'" + houseMap.get(house) + "','" + cityMap.get(city) + "','" + address_line1 + "','" + address_line2 + "','" + payment_status_id + "','" + fee_id + "')");

                JOptionPane.showMessageDialog(this, "Successfully Added", "info", JOptionPane.INFORMATION_MESSAGE);
                loadStudents();
                reset();
            } catch (Exception e) {
                log1.warning(e.toString());
            }

        }

    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:

        int selectedRow = jTable2.getSelectedRow();
        String student_no = String.valueOf(jTable2.getValueAt(selectedRow, 0));

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please Select a Row to Update", "Warning", JOptionPane.WARNING_MESSAGE);
        } else {

            String fname = jTextField8.getText();
            String lname = jTextField9.getText();
            Date dob = jDateChooser1.getDate();
            String gender = String.valueOf(jComboBox5.getSelectedItem());
            String grade = String.valueOf(jComboBox8.getSelectedItem());
            String className = String.valueOf(jComboBox1.getSelectedItem());
            String Guardian_mobile = jTextField12.getText();
            String guardian_name = jTextField11.getText();
            String house = String.valueOf(jComboBox6.getSelectedItem());
            String city = String.valueOf(jComboBox7.getSelectedItem());
            String address_line1 = jTextField13.getText();
            String address_line2 = jTextField14.getText();

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            if (fname.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Enter the First Name", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (lname.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Enter the Last Name", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (dob == null) {
                JOptionPane.showMessageDialog(this, "Please Enter Date of Birth", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (gender.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select Gender", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (grade.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select Grade", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (className.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select Class", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (Guardian_mobile.matches("^07[0|1|2|4|5|6|7|8][0-9]{8}$")) {
                JOptionPane.showMessageDialog(this, "THe Entered Mobile is not Accepted", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (guardian_name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Enter the Guardian Name", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (house.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select Student's House", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (city.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select a City", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (address_line1.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Enter the Address Line 1", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (address_line2.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Enter the Address Line 2", "Warning", JOptionPane.WARNING_MESSAGE);
            } else {

                try {
                    ResultSet resultSet1 = MySQL.execute("SELECT `id` AS `gc_id` FROM `grade_has_class` WHERE `grade_id`='" + gradeMap.get(grade) + "' AND `class_id`='" + classMap.get(className) + "'");
                    resultSet1.next();
                    String grade_has_class_id = resultSet1.getString(String.valueOf("gc_id"));

                    MySQL.execute("UPDATE `student` SET"
                            + "`grade_has_class_id`='" + grade_has_class_id + "',`fname`='" + fname + "',`lname`='" + lname + "',`dob`='" + sdf.format(dob) + "',"
                            + "`guardian_lname`='" + guardian_name + "',`guardian_mobile`='" + Guardian_mobile + "',`gender_id`='" + genderMap.get(gender) + "',"
                            + "`house_id`='" + houseMap.get(house) + "',`city_id`='" + cityMap.get(city) + "',`address_line1`='" + address_line1 + "',"
                            + "`address_line2`='" + address_line2 + "'"
                            + "WHERE `student`.`id`='" + student_no + "'");

                    JOptionPane.showMessageDialog(this, "Successfully Updated", "info", JOptionPane.INFORMATION_MESSAGE);
                    loadStudents();
                    reset();

                } catch (Exception e) {
                     log1.warning(e.toString());
                }

            }

        }
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jTable2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable2MouseClicked
        // TODO add your handling code here:
        if (evt.getClickCount() == 2) {

            jButton5.setEnabled(false);
            jButton6.setEnabled(true);
            jButton7.setEnabled(true);
            jTable2.setEnabled(false);

            int selectedRow = jTable2.getSelectedRow();

            String fname = String.valueOf(jTable2.getValueAt(selectedRow, 1));
            jTextField8.setText(fname);

            String lname = String.valueOf(jTable2.getValueAt(selectedRow, 2));
            jTextField9.setText(lname);

            String dob = String.valueOf(jTable2.getValueAt(selectedRow, 3));
            Date date;
            try {
                date = new SimpleDateFormat("yyyy-MM-dd").parse(dob);
                jDateChooser1.setDate(date);
            } catch (Exception e) {
                log1.warning(e.toString());
            }

            String gender = String.valueOf(jTable2.getValueAt(selectedRow, 4));
            jComboBox5.setSelectedItem(gender);

            String grade = String.valueOf(jTable2.getValueAt(selectedRow, 5));
            jComboBox8.setSelectedItem(grade);

            String className = String.valueOf(jTable2.getValueAt(selectedRow, 6));
            jComboBox1.setSelectedItem(className);

            String guardian_mobile = String.valueOf(jTable2.getValueAt(selectedRow, 7));
            jTextField12.setText(guardian_mobile);

            String guardian_name = String.valueOf(jTable2.getValueAt(selectedRow, 8));
            jTextField11.setText(guardian_name);

            String house = String.valueOf(jTable2.getValueAt(selectedRow, 9));
            jComboBox6.setSelectedItem(house);

            String city = String.valueOf(jTable2.getValueAt(selectedRow, 10));
            jComboBox7.setSelectedItem(city);

            String address = String.valueOf(jTable2.getValueAt(selectedRow, 11));
            String[] parts = address.split(" ");
            String address_line_1 = parts[0];
            String address_line_2 = parts[1];

            jTextField13.setText(address_line_1);
            jTextField14.setText(address_line_2);

        } else {
            jButton5.setEnabled(true);
            jButton6.setEnabled(false);
            jButton7.setEnabled(false);

            jTable2.setEnabled(true);

            reset();
        }
    }//GEN-LAST:event_jTable2MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:

        /*jComboBox2 = class , jComboBox3 = grade , jTetField1 = studentID*/
        if ((!jTextField1.getText().equals(""))) {
            String s_id = String.valueOf(jTextField1.getText());

            try {
                ResultSet rs = MySQL.execute(query + "WHERE `student`.`id`= '" + s_id + "' ORDER BY `student`.`id` ASC");

                DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
                model.setRowCount(0);
                while (rs.next()) {
                    Vector<String> v = new Vector<>();

                    v.add(rs.getString("student.id"));
                    v.add(rs.getString("fname"));
                    v.add(rs.getString("lname"));
                    v.add(rs.getString("dob"));
                    v.add(rs.getString("gender"));
                    v.add(rs.getString("grade"));
                    v.add(rs.getString("class"));
                    v.add(rs.getString("guardian_mobile"));
                    v.add(rs.getString("guardian_lname"));
                    v.add(rs.getString("house.name"));
                    v.add(rs.getString("city.name"));
                    v.add(rs.getString("address_line1") + " " + rs.getString("address_line2"));

                    model.addRow(v);
                    jTable2.setModel(model);
                }
            } catch (Exception e) {
                 log1.warning(e.toString());
            }

        } else if ((jComboBox3.getSelectedItem() != "Select") && (jComboBox2.getSelectedItem() == "Select")) {
            String grade = String.valueOf(jComboBox3.getSelectedItem());

            try {
                ResultSet rs = MySQL.execute(query + "WHERE `grade`.`grade`= '" + grade + "' ORDER BY `student`.`id` ASC");

                DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
                model.setRowCount(0);
                while (rs.next()) {
                    Vector<String> v = new Vector<>();

                    v.add(rs.getString("student.id"));
                    v.add(rs.getString("fname"));
                    v.add(rs.getString("lname"));
                    v.add(rs.getString("dob"));
                    v.add(rs.getString("gender"));
                    v.add(rs.getString("grade"));
                    v.add(rs.getString("class"));
                    v.add(rs.getString("guardian_mobile"));
                    v.add(rs.getString("guardian_lname"));
                    v.add(rs.getString("house.name"));
                    v.add(rs.getString("city.name"));
                    v.add(rs.getString("address_line1") + " " + rs.getString("address_line2"));

                    model.addRow(v);
                    jTable2.setModel(model);
                }
            } catch (Exception e) {
               log1.warning(e.toString());
            }

        } else if ((jComboBox3.getSelectedItem() == "Select") && (jComboBox2.getSelectedItem() != "Select")) {
            String className = String.valueOf(jComboBox2.getSelectedItem());

            try {
                ResultSet rs = MySQL.execute(query + "WHERE `class`.`class`= '" + className + "' ORDER BY `student`.`id` ASC");

                DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
                model.setRowCount(0);
                while (rs.next()) {
                    Vector<String> v = new Vector<>();

                    v.add(rs.getString("student.id"));
                    v.add(rs.getString("fname"));
                    v.add(rs.getString("lname"));
                    v.add(rs.getString("dob"));
                    v.add(rs.getString("gender"));
                    v.add(rs.getString("grade"));
                    v.add(rs.getString("class"));
                    v.add(rs.getString("guardian_mobile"));
                    v.add(rs.getString("guardian_lname"));
                    v.add(rs.getString("house.name"));
                    v.add(rs.getString("city.name"));
                    v.add(rs.getString("address_line1") + " " + rs.getString("address_line2"));

                    model.addRow(v);
                    jTable2.setModel(model);
                }
            } catch (Exception e) {
                 log1.warning(e.toString());
            }

        } else if ((jComboBox3.getSelectedItem() != "Select") && (jComboBox2.getSelectedItem() != "Select")) {
            String grade = String.valueOf(jComboBox3.getSelectedItem());
            String className = String.valueOf(jComboBox2.getSelectedItem());
            try {
                ResultSet rs = MySQL.execute(query + "WHERE `grade`.`grade`= '" + grade + "' AND `class`.`class`='" + className + "' ORDER BY `student`.`id` ASC");

                DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
                model.setRowCount(0);
                while (rs.next()) {
                    Vector<String> v = new Vector<>();

                    v.add(rs.getString("student.id"));
                    v.add(rs.getString("fname"));
                    v.add(rs.getString("lname"));
                    v.add(rs.getString("dob"));
                    v.add(rs.getString("gender"));
                    v.add(rs.getString("grade"));
                    v.add(rs.getString("class"));
                    v.add(rs.getString("guardian_mobile"));
                    v.add(rs.getString("guardian_lname"));
                    v.add(rs.getString("house.name"));
                    v.add(rs.getString("city.name"));
                    v.add(rs.getString("address_line1") + " " + rs.getString("address_line2"));

                    model.addRow(v);
                    jTable2.setModel(model);
                }
            } catch (Exception e) {
                 log1.warning(e.toString());
            }

        } else if ((jComboBox3.getSelectedItem() == "Select") && (jComboBox2.getSelectedItem() == "Select") && (jTextField1.getText().equals(""))) {
            loadStudents();
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        // TODO add your handling code here:

        try {

            HashMap<String, Object> map = new HashMap<>();
            String reportPath = "src/reports/StudentList.jasper";
            java.lang.Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3307/sms_db_new", "root", "piyumi123@Gaya");

            JasperPrint report = JasperFillManager.fillReport(reportPath, map, connection);
            JasperViewer.viewReport(report, false);

        } catch (Exception e) {
            log1.warning(e.toString());
        }


    }//GEN-LAST:event_jButton8ActionPerformed

    private void jLabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseClicked
        // TODO add your handling code here:
        studentManagement.removeStudentPanel();
    }//GEN-LAST:event_jLabel5MouseClicked

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:
        int selectedRow = jTable2.getSelectedRow();
        String student_no = String.valueOf(jTable2.getValueAt(selectedRow, 0));

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please Select a Row to Update", "Warning", JOptionPane.WARNING_MESSAGE);
        } else {
            String fname = jTextField8.getText();
            String lname = jTextField9.getText();
            Date dob = jDateChooser1.getDate();
            String gender = String.valueOf(jComboBox5.getSelectedItem());
            String grade = String.valueOf(jComboBox8.getSelectedItem());
            String className = String.valueOf(jComboBox1.getSelectedItem());
            String Guardian_mobile = jTextField12.getText();
            String guardian_name = jTextField11.getText();
            String house = String.valueOf(jComboBox6.getSelectedItem());
            String city = String.valueOf(jComboBox7.getSelectedItem());
            String address_line1 = jTextField13.getText();
            String address_line2 = jTextField14.getText();

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd ");

            if (fname.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Enter the First Name to Print Studen ID", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (lname.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Enter the Last Name to Print Studen ID", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (dob == null) {
                JOptionPane.showMessageDialog(this, "Please Enter Date of Birth to Print Studen ID", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (gender.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select Gender to Print Studen ID", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (grade.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select Grade to Print Studen ID", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (className.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select Class to Print Studen ID", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (Guardian_mobile.matches("^07[0|1|2|4|5|6|7|8][0-9]{8}$")) {
                JOptionPane.showMessageDialog(this, "The Entered Mobile is not Accepted", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (guardian_name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Enter the Guardian Name to Print Studen ID", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (house.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select Student's House to Print Studen ID", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (city.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select a City to Print Studen ID", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (address_line1.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Enter the Address Line 1 to Print Studen ID", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (address_line2.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Enter the Address Line 2 to Print Studen ID", "Warning", JOptionPane.WARNING_MESSAGE);
            } else {

                try {

                    HashMap<String, Object> parameters = new HashMap<>();
                    parameters.put("Parameter1", student_no);
                    parameters.put("Parameter2", fname);
                    parameters.put("Parameter3", lname);
                    parameters.put("Parameter4", sdf.format(dob));
                    parameters.put("Parameter5", gender);
                    parameters.put("Parameter6", grade);
                    parameters.put("Parameter7", className);
                    parameters.put("Parameter8", house);

                    JREmptyDataSource datasource = new JREmptyDataSource();
                    JasperPrint report = JasperFillManager.fillReport("src/reports/studentId.jasper", parameters, datasource);
                    JasperViewer.viewReport(report, false);
                } catch (Exception e) {
                    log1.warning(e.toString());
                }

            }

        }

    }//GEN-LAST:event_jButton7ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JComboBox<String> jComboBox3;
    private javax.swing.JComboBox<String> jComboBox5;
    private javax.swing.JComboBox<String> jComboBox6;
    private javax.swing.JComboBox<String> jComboBox7;
    private javax.swing.JComboBox<String> jComboBox8;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField11;
    private javax.swing.JTextField jTextField12;
    private javax.swing.JTextField jTextField13;
    private javax.swing.JTextField jTextField14;
    private javax.swing.JTextField jTextField8;
    private javax.swing.JTextField jTextField9;
    // End of variables declaration//GEN-END:variables
}
