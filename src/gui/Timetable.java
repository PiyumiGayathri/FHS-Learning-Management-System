/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package gui;

import static gui.Home.log1;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.charts.JRDataRange;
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
public class Timetable extends javax.swing.JPanel {

    /**
     * Creates new form Timetable
     */
    private TimetableManagement timetableManagement;

    private HashMap<String, String> subjectMap = new HashMap<>();
    private HashMap<String, String> gradeMap = new HashMap<>();
    private HashMap<String, String> teacherMap = new HashMap<>();
    private HashMap<String, String> dayMap = new HashMap<>();
    private HashMap<String, String> periodMap = new HashMap<>();
    private HashMap<String, String> NameMap = new HashMap<>();

    public Timetable(TimetableManagement timetableManagement) {
        initComponents();
        loadDays();
        loadGrade();
        loadPeriods();
        loadSubjects();
        loadTeachers();
        loadTimeTable();
        loadCodes();
        this.timetableManagement = timetableManagement;
    }

    private void loadTimeTable() {
        try {
            ResultSet rs = MySQL.execute("SELECT * FROM `time_table` INNER JOIN `day` ON `time_table`.`day_id`=`day`.`id`"
                    + "INNER JOIN `period` ON `time_table`.`period_id`=`period`.`id`"
                    + "INNER JOIN `title_grade` ON `time_table`.`title_grade_id`=`title_grade`.`id`"
                    + "INNER JOIN `grade` ON `grade`.`id`=`title_grade`.`grade_id`"
                    + "INNER JOIN `subject` ON `time_table`.`subject_id`=`subject`.`id`"
                    + "INNER JOIN `teacher` ON `subject`.`teacher_id`=`teacher`.`id` ORDER BY `grade`,`day`.`name`,`period`.`name` ASC");

            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0);
            while (rs.next()) {
                Vector<String> v = new Vector<>();

                v.add(rs.getString("time_table.id"));
                v.add(rs.getString("title_grade.code"));
                v.add(rs.getString("title_grade.name"));
                v.add(rs.getString("grade"));
                v.add(rs.getString("day.name"));
                v.add(rs.getString("period.name"));
                v.add(rs.getString("period.time_slot"));
                v.add(rs.getString("subject.name"));
                v.add(rs.getString("teacher.fname") + " " + rs.getString("teacher.lname"));

                model.addRow(v);
                jTable1.setModel(model);
            }
        } catch (Exception e) {
             log1.warning(e.toString());
        }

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
        jComboBox1.setModel(model1);
        jComboBox5.setModel(model1);

    }

    private void loadSubjects() {
        ResultSet resultset = MySQL.execute("SELECT * FROM `subject`");
        Vector v = new Vector();
        v.add("Select");

        try {
            while (resultset.next()) {
                v.add(resultset.getString("name"));
                subjectMap.put(resultset.getString("name"), resultset.getString("id"));
            }
        } catch (Exception e) {
            log1.warning(e.toString());
        }

        DefaultComboBoxModel model1 = new DefaultComboBoxModel(v);
        jComboBox4.setModel(model1);

    }

    private void loadTeachers() {
        ResultSet resultset = MySQL.execute("SELECT * FROM `teacher`");
        Vector v = new Vector();
        v.add("Select");

        try {
            while (resultset.next()) {
                v.add(resultset.getString("fname") + " " + resultset.getString("lname"));
                teacherMap.put(resultset.getString("fname") + " " + resultset.getString("lname"), resultset.getString("id"));
            }
        } catch (Exception e) {
            log1.warning(e.toString());
        }

        DefaultComboBoxModel model1 = new DefaultComboBoxModel(v);
        jComboBox6.setModel(model1);

    }

    private void loadPeriods() {
        ResultSet resultset = MySQL.execute("SELECT * FROM `period`");
        Vector v = new Vector();
        v.add("Select");

        try {
            while (resultset.next()) {
                v.add(resultset.getString("name"));
                periodMap.put(resultset.getString("name"), resultset.getString("id"));
            }
        } catch (Exception e) {
             log1.warning(e.toString());
        }

        DefaultComboBoxModel model1 = new DefaultComboBoxModel(v);
        jComboBox3.setModel(model1);

    }

    private void loadDays() {
        ResultSet resultset = MySQL.execute("SELECT * FROM `day`");
        Vector v = new Vector();
        v.add("Select");

        try {
            while (resultset.next()) {
                v.add(resultset.getString("name"));
                dayMap.put(resultset.getString("name"), resultset.getString("id"));
            }
        } catch (Exception e) {
            log1.warning(e.toString());
        }

        DefaultComboBoxModel model1 = new DefaultComboBoxModel(v);
        jComboBox2.setModel(model1);
        jComboBox8.setModel(model1);

    }

    private void loadCodes() {
        ResultSet resultset = MySQL.execute("SELECT * FROM `title_grade`");
        Vector v = new Vector();
        v.add("Select");

        try {
            while (resultset.next()) {
                v.add(resultset.getString("code"));
                NameMap.put(resultset.getString("code"), resultset.getString("id"));
            }
        } catch (Exception e) {
            log1.warning(e.toString());
        }

        DefaultComboBoxModel model1 = new DefaultComboBoxModel(v);
        jComboBox7.setModel(model1);
    }

    private void reset() {

        jComboBox4.setSelectedIndex(0);
        jComboBox6.setSelectedIndex(0);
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
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jComboBox3 = new javax.swing.JComboBox<>();
        jComboBox4 = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        jComboBox6 = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        jComboBox5 = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jComboBox7 = new javax.swing.JComboBox<>();
        jLabel12 = new javax.swing.JLabel();
        jComboBox8 = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();

        setPreferredSize(new java.awt.Dimension(1224, 724));

        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 153, 153), 5));

        jLabel1.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jLabel1.setText("Schedule Timetable");

        jLabel2.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jLabel2.setText("Time Table Name");

        jTextField1.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N

        jLabel3.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jLabel3.setText("Grade");

        jComboBox1.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel4.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jLabel4.setText("Day");

        jComboBox2.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel5.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jLabel5.setText("Period");

        jLabel6.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jLabel6.setText("Subject");

        jButton1.setBackground(new java.awt.Color(45, 118, 118));
        jButton1.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jButton1.setText("Add Schedule");
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(45, 118, 118));
        jButton2.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jButton2.setText("Update Schedule");
        jButton2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton2.setEnabled(false);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jComboBox3.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jComboBox3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jComboBox4.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jComboBox4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBox4.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox4ItemStateChanged(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jLabel9.setText("Teacher");

        jComboBox6.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jComboBox6.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jComboBox4, javax.swing.GroupLayout.PREFERRED_SIZE, 209, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jComboBox2, javax.swing.GroupLayout.Alignment.LEADING, 0, 209, Short.MAX_VALUE)
                                    .addComponent(jComboBox1, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jTextField1, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jComboBox3, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addComponent(jComboBox6, javax.swing.GroupLayout.PREFERRED_SIZE, 209, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel1)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE))
                .addGap(0, 33, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBox4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel9)
                .addGap(9, 9, 9)
                .addComponent(jComboBox6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21)
                .addComponent(jButton1)
                .addGap(18, 18, 18)
                .addComponent(jButton2)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "id", "TimeTable Code", "Name", "Grade", "Day", "Period", "Time Slot", "Subject", "Teacher"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(0).setResizable(false);
            jTable1.getColumnModel().getColumn(0).setPreferredWidth(10);
            jTable1.getColumnModel().getColumn(1).setResizable(false);
            jTable1.getColumnModel().getColumn(2).setResizable(false);
            jTable1.getColumnModel().getColumn(2).setPreferredWidth(100);
            jTable1.getColumnModel().getColumn(3).setResizable(false);
            jTable1.getColumnModel().getColumn(3).setPreferredWidth(10);
            jTable1.getColumnModel().getColumn(4).setResizable(false);
            jTable1.getColumnModel().getColumn(4).setPreferredWidth(20);
            jTable1.getColumnModel().getColumn(5).setResizable(false);
            jTable1.getColumnModel().getColumn(5).setPreferredWidth(60);
            jTable1.getColumnModel().getColumn(6).setResizable(false);
            jTable1.getColumnModel().getColumn(6).setPreferredWidth(60);
            jTable1.getColumnModel().getColumn(7).setResizable(false);
            jTable1.getColumnModel().getColumn(7).setPreferredWidth(40);
            jTable1.getColumnModel().getColumn(8).setResizable(false);
            jTable1.getColumnModel().getColumn(8).setPreferredWidth(100);
        }

        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 153, 153), 5));

        jLabel7.setFont(new java.awt.Font("SansSerif", 0, 36)); // NOI18N
        jLabel7.setText("Search TimeTable");

        jButton3.setBackground(new java.awt.Color(45, 118, 118));
        jButton3.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jButton3.setText("Search ");
        jButton3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton3.setOpaque(true);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jComboBox5.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jComboBox5.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel8.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jLabel8.setText("Grade");

        jLabel11.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jLabel11.setText("Code");

        jComboBox7.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jComboBox7.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel12.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jLabel12.setText("Day");

        jComboBox8.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jComboBox8.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(jComboBox5, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(81, 81, 81)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jComboBox7, 0, 164, Short.MAX_VALUE))
                        .addGap(69, 69, 69)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jComboBox8, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel7)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jComboBox7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jComboBox5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel12)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jComboBox8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton3))))
                .addContainerGap(55, Short.MAX_VALUE))
        );

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/close.png"))); // NOI18N
        jLabel10.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel10.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel10MouseClicked(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(45, 118, 118));
        jButton4.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jButton4.setText("Print Timetable");
        jButton4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton4.setOpaque(true);
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 279, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 864, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addContainerGap(24, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(jLabel10)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton4)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(82, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel10MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel10MouseClicked
        // TODO add your handling code here:
        timetableManagement.removeTimetablePanel();
    }//GEN-LAST:event_jLabel10MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        String name = jTextField1.getText();
        String grade = String.valueOf(jComboBox1.getSelectedItem());
        String day = String.valueOf(jComboBox2.getSelectedItem());
        String period = String.valueOf(jComboBox3.getSelectedItem());
        String subject = String.valueOf(jComboBox4.getSelectedItem());
        String teacher = String.valueOf(jComboBox6.getSelectedItem());

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter the Title for the Time Table", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (grade.equals("Select")) {
            JOptionPane.showMessageDialog(this, "Please Select Grade", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (subject.equals("Select")) {
            JOptionPane.showMessageDialog(this, "Please Select Subject", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (day.equals("Select")) {
            JOptionPane.showMessageDialog(this, "Please Select Day", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (teacher.equals("Select")) {
            JOptionPane.showMessageDialog(this, "Please Select Teacher", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (period.equals("Select")) {
            JOptionPane.showMessageDialog(this, "Please Select Period", "Warning", JOptionPane.WARNING_MESSAGE);
        } else {
            long code = System.currentTimeMillis();
            String timeTable_code = code + "_G" + grade;
            try {
                MySQL.execute("INSERT INTO `title_grade` (`name`,`grade_id`,`code`) VALUES ('" + name + "','" + gradeMap.get(grade) + "','" + timeTable_code + "')");

                ResultSet resultSet = MySQL.execute("SELECT * FROM `title_grade` WHERE `code`='" + timeTable_code + "'");
                while (resultSet.next()) {
                    String title_grade_id = resultSet.getString("id");
                    MySQL.execute("INSERT INTO `time_table` (`title_grade_id`,`subject_id`,`day_id`,`period_id`) "
                            + "VALUES ('" + Integer.parseInt(title_grade_id) + "','" + subjectMap.get(subject) + "','" + dayMap.get(day) + "','" + periodMap.get(period) + "')");

                }

                JOptionPane.showMessageDialog(this, "Successfully Added", "info", JOptionPane.INFORMATION_MESSAGE);
                loadTimeTable();
                reset();
            } catch (Exception e) {
                log1.warning(e.toString());
            }
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private String title_grade_id;

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // TODO add your handling code here:
        if (evt.getClickCount() == 2) {

            jButton2.setEnabled(true);
            jButton1.setEnabled(false);
            jTable1.setEnabled(false);

            int selectedRow = jTable1.getSelectedRow();

            String timeTableName = String.valueOf(jTable1.getValueAt(selectedRow, 2));
            jTextField1.setText(timeTableName);

            String grade = String.valueOf(jTable1.getValueAt(selectedRow, 3));
            jComboBox1.setSelectedItem(grade);

            String day = String.valueOf(jTable1.getValueAt(selectedRow, 4));
            jComboBox2.setSelectedItem(day);

            String period = String.valueOf(jTable1.getValueAt(selectedRow, 5));
            jComboBox3.setSelectedItem(period);

            String subject = String.valueOf(jTable1.getValueAt(selectedRow, 7));
            jComboBox4.setSelectedItem(subject);

            String teacher = String.valueOf(jTable1.getValueAt(selectedRow, 8));
            jComboBox6.setSelectedItem(teacher);
        } else {
            jButton2.setEnabled(false);
            jButton1.setEnabled(true);
            jTable1.setEnabled(true);

            reset();
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        int selectedRow = jTable1.getSelectedRow();
        String timetable_id = String.valueOf(jTable1.getValueAt(selectedRow, 0));
        String code = String.valueOf(jTable1.getValueAt(selectedRow, 1));

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please Select a Row to Update", "Warning", JOptionPane.WARNING_MESSAGE);
        } else {
            String name = jTextField1.getText();
            String grade = String.valueOf(jComboBox1.getSelectedItem());
            String day = String.valueOf(jComboBox2.getSelectedItem());
            String period = String.valueOf(jComboBox3.getSelectedItem());
            String subject = String.valueOf(jComboBox4.getSelectedItem());
            String teacher = String.valueOf(jComboBox6.getSelectedItem());

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Enter the Title for the Time Table", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (grade.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select Grade", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (subject.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select Subject", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (day.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select Day", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (teacher.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select Teacher", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (period.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select Period", "Warning", JOptionPane.WARNING_MESSAGE);
            } else {
                try {
                    ResultSet resultSet = MySQL.execute("SELECT * FROM `title_grade` WHERE `code`='" + code + "' ");
                    if (resultSet.next()) {
                        String title_grade_id = resultSet.getString("id");

                        MySQL.execute("UPDATE `title_grade` SET `name`='" + name + "',`grade_id`='" + gradeMap.get(grade) + "' WHERE `code`='" + code + "'");

                        MySQL.execute("UPDATE `time_table` SET `title_grade_id`='" + title_grade_id + "',`subject_id`='" + subjectMap.get(subject) + "',"
                                + "`day_id`='" + dayMap.get(day) + "',`period_id`='" + periodMap.get(period) + "'"
                                + " WHERE `id`='" + timetable_id + "'");

                    } else {
                        long newCode = System.currentTimeMillis();
                        String timeTable_code = newCode + "_G" + grade;

                        MySQL.execute("INSERT INTO `title_grade` (`name`,`grade_id`,`code`) VALUES ('" + name + "','" + gradeMap.get(grade) + "','" + timeTable_code + "')");

                        ResultSet resultSet2 = MySQL.execute("SELECT * FROM `title_grade` WHERE `code`='" + timeTable_code + "'");
                        String title_grade_id = resultSet2.getString("id");

                        MySQL.execute("UPDATE `time_table` SET `title_grade_id`='" + title_grade_id + "',`subject_id`='" + subjectMap.get(subject) + "',"
                                + "`day_id`='" + dayMap.get(day) + "',`period_id`='" + periodMap.get(period) + "'"
                                + " WHERE `id`='" + timetable_id + "'");

                    }
                    JOptionPane.showMessageDialog(this, "Successfully Updated", "info", JOptionPane.INFORMATION_MESSAGE);
                    loadTimeTable();
                    jComboBox4.setSelectedIndex(0);
                    jComboBox6.setSelectedIndex(0);
                    jTextField1.setText("");
                    jComboBox1.setSelectedIndex(0);
                    jComboBox2.setSelectedIndex(0);
                    jComboBox3.setSelectedIndex(0);
                    
                } catch (Exception e) {
                    log1.warning(e.toString());

                }
            }
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jComboBox4ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox4ItemStateChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox4ItemStateChanged

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:

        String query = "SELECT * FROM `time_table` INNER JOIN `day` ON `time_table`.`day_id`=`day`.`id`"
                + "INNER JOIN `period` ON `time_table`.`period_id`=`period`.`id`"
                + "INNER JOIN `title_grade` ON `time_table`.`title_grade_id`=`title_grade`.`id`"
                + "INNER JOIN `grade` ON `grade`.`id`=`title_grade`.`grade_id`"
                + "INNER JOIN `subject` ON `time_table`.`subject_id`=`subject`.`id`"
                + "INNER JOIN `teacher` ON `subject`.`teacher_id`=`teacher`.`id`";

        /*
            jComboBox5 - grade
            jComboBox7 - code
            jComboBox8 - day
         */
        if ((jComboBox5.getSelectedItem() == "Select") && (jComboBox7.getSelectedItem() == "Select") && (jComboBox8.getSelectedItem() == "Select")) {
            loadTimeTable();

        } else if ((jComboBox5.getSelectedItem() != "Select") && (jComboBox7.getSelectedItem() == "Select") && (jComboBox8.getSelectedItem() == "Select")) {
            String grade = String.valueOf(jComboBox5.getSelectedItem());
            try {
                ResultSet rs = MySQL.execute(query + "WHERE `grade`='" + grade + "'");
                DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
                model.setRowCount(0);
                while (rs.next()) {
                    Vector<String> v = new Vector<>();

                    v.add(rs.getString("time_table.id"));
                    v.add(rs.getString("title_grade.code"));
                    v.add(rs.getString("title_grade.name"));
                    v.add(rs.getString("grade"));
                    v.add(rs.getString("day.name"));
                    v.add(rs.getString("period.name"));
                    v.add(rs.getString("period.time_slot"));
                    v.add(rs.getString("subject.name"));
                    v.add(rs.getString("teacher.fname") + " " + rs.getString("teacher.lname"));

                    model.addRow(v);
                    jTable1.setModel(model);
                }
            } catch (Exception e) {
                log1.warning(e.toString());

            }

        } else if ((jComboBox5.getSelectedItem() == "Select") && (jComboBox7.getSelectedItem() != "Select") && (jComboBox8.getSelectedItem() == "Select")) {
            String title_grade_code = String.valueOf(jComboBox7.getSelectedItem());

            try {
                ResultSet rs = MySQL.execute(query + "WHERE `code`='" + title_grade_code + "'");
                DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
                model.setRowCount(0);
                while (rs.next()) {
                    Vector<String> v = new Vector<>();

                    v.add(rs.getString("time_table.id"));
                    v.add(rs.getString("title_grade.code"));
                    v.add(rs.getString("title_grade.name"));
                    v.add(rs.getString("grade"));
                    v.add(rs.getString("day.name"));
                    v.add(rs.getString("period.name"));
                    v.add(rs.getString("period.time_slot"));
                    v.add(rs.getString("subject.name"));
                    v.add(rs.getString("teacher.fname") + " " + rs.getString("teacher.lname"));

                    model.addRow(v);
                    jTable1.setModel(model);
                }
            } catch (Exception e) {
               log1.warning(e.toString());

            }

        } else if ((jComboBox5.getSelectedItem() == "Select") && (jComboBox7.getSelectedItem() == "Select") && (jComboBox8.getSelectedItem() != "Select")) {
            String day = String.valueOf(jComboBox8.getSelectedItem());

            try {
                ResultSet rs = MySQL.execute(query + "WHERE `day`.`name`='" + day + "'");
                DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
                model.setRowCount(0);
                while (rs.next()) {
                    Vector<String> v = new Vector<>();

                    v.add(rs.getString("time_table.id"));
                    v.add(rs.getString("title_grade.code"));
                    v.add(rs.getString("title_grade.name"));
                    v.add(rs.getString("grade"));
                    v.add(rs.getString("day.name"));
                    v.add(rs.getString("period.name"));
                    v.add(rs.getString("period.time_slot"));
                    v.add(rs.getString("subject.name"));
                    v.add(rs.getString("teacher.fname") + " " + rs.getString("teacher.lname"));

                    model.addRow(v);
                    jTable1.setModel(model);
                }
            } catch (Exception e) {
               log1.warning(e.toString());

            }

        } else if ((jComboBox5.getSelectedItem() != "Select") && (jComboBox7.getSelectedItem() != "Select") && (jComboBox8.getSelectedItem() == "Select")) {
            String grade = String.valueOf(jComboBox5.getSelectedItem());
            String title_grade_code = String.valueOf(jComboBox7.getSelectedItem());

            try {
                ResultSet rs = MySQL.execute(query + "WHERE `grade`='" + grade + "' AND `code`='" + title_grade_code + "'");
                DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
                model.setRowCount(0);
                while (rs.next()) {
                    Vector<String> v = new Vector<>();

                    v.add(rs.getString("time_table.id"));
                    v.add(rs.getString("title_grade.code"));
                    v.add(rs.getString("title_grade.name"));
                    v.add(rs.getString("grade"));
                    v.add(rs.getString("day.name"));
                    v.add(rs.getString("period.name"));
                    v.add(rs.getString("period.time_slot"));
                    v.add(rs.getString("subject.name"));
                    v.add(rs.getString("teacher.fname") + " " + rs.getString("teacher.lname"));

                    model.addRow(v);
                    jTable1.setModel(model);
                }
            } catch (Exception e) {
               log1.warning(e.toString());

            }

        } else if ((jComboBox5.getSelectedItem() != "Select") && (jComboBox7.getSelectedItem() == "Select") && (jComboBox8.getSelectedItem() != "Select")) {
            String grade = String.valueOf(jComboBox5.getSelectedItem());
            String day = String.valueOf(jComboBox8.getSelectedItem());

            try {
                ResultSet rs = MySQL.execute(query + "WHERE `grade`='" + grade + "' AND `day`.`name`='" + day + "'");
                DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
                model.setRowCount(0);
                while (rs.next()) {
                    Vector<String> v = new Vector<>();

                    v.add(rs.getString("time_table.id"));
                    v.add(rs.getString("title_grade.code"));
                    v.add(rs.getString("title_grade.name"));
                    v.add(rs.getString("grade"));
                    v.add(rs.getString("day.name"));
                    v.add(rs.getString("period.name"));
                    v.add(rs.getString("period.time_slot"));
                    v.add(rs.getString("subject.name"));
                    v.add(rs.getString("teacher.fname") + " " + rs.getString("teacher.lname"));

                    model.addRow(v);
                    jTable1.setModel(model);
                }
            } catch (Exception e) {
               log1.warning(e.toString());

            }

        } else if ((jComboBox5.getSelectedItem() == "Select") && (jComboBox7.getSelectedItem() != "Select") && (jComboBox8.getSelectedItem() != "Select")) {
            String title_grade_code = String.valueOf(jComboBox7.getSelectedItem());
            String day = String.valueOf(jComboBox8.getSelectedItem());

            try {
                ResultSet rs = MySQL.execute(query + "WHERE `day`.`name`='" + day + "' AND `code`='" + title_grade_code + "'");
                DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
                model.setRowCount(0);
                while (rs.next()) {
                    Vector<String> v = new Vector<>();

                    v.add(rs.getString("time_table.id"));
                    v.add(rs.getString("title_grade.code"));
                    v.add(rs.getString("title_grade.name"));
                    v.add(rs.getString("grade"));
                    v.add(rs.getString("day.name"));
                    v.add(rs.getString("period.name"));
                    v.add(rs.getString("period.time_slot"));
                    v.add(rs.getString("subject.name"));
                    v.add(rs.getString("teacher.fname") + " " + rs.getString("teacher.lname"));

                    model.addRow(v);
                    jTable1.setModel(model);
                }
            } catch (Exception e) {
              log1.warning(e.toString());

            }

        } else if ((jComboBox5.getSelectedItem() != "Select") && (jComboBox7.getSelectedItem() != "Select") && (jComboBox8.getSelectedItem() != "Select")) {
            String grade = String.valueOf(jComboBox5.getSelectedItem());
            String title_grade_code = String.valueOf(jComboBox7.getSelectedItem());
            String day = String.valueOf(jComboBox8.getSelectedItem());

            try {
                ResultSet rs = MySQL.execute(query + "WHERE `grade`='" + grade + "' AND `code`='" + title_grade_code + "' AND `day`.`name`='" + day + "'");
                DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
                model.setRowCount(0);
                while (rs.next()) {
                    Vector<String> v = new Vector<>();

                    v.add(rs.getString("time_table.id"));
                    v.add(rs.getString("title_grade.code"));
                    v.add(rs.getString("title_grade.name"));
                    v.add(rs.getString("grade"));
                    v.add(rs.getString("day.name"));
                    v.add(rs.getString("period.name"));
                    v.add(rs.getString("period.time_slot"));
                    v.add(rs.getString("subject.name"));
                    v.add(rs.getString("teacher.fname") + " " + rs.getString("teacher.lname"));

                    model.addRow(v);
                    jTable1.setModel(model);
                }
            } catch (Exception e) {
               log1.warning(e.toString());

            }
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        try {
            HashMap<String, Object> map = new HashMap<>();
            String reportPath = "src/reports/TimeTable.jasper";

            JRDataSource datasource = new JRTableModelDataSource(jTable1.getModel());
            JasperPrint report = JasperFillManager.fillReport(reportPath, map, datasource);
            JasperViewer.viewReport(report, false);

        } catch (Exception e) {
         log1.warning(e.toString());

        }
    }//GEN-LAST:event_jButton4ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JComboBox<String> jComboBox3;
    private javax.swing.JComboBox<String> jComboBox4;
    private javax.swing.JComboBox<String> jComboBox5;
    private javax.swing.JComboBox<String> jComboBox6;
    private javax.swing.JComboBox<String> jComboBox7;
    private javax.swing.JComboBox<String> jComboBox8;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
