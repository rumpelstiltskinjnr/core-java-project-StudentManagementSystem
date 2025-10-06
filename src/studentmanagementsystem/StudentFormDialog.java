/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package studentmanagementsystem;

/**
 *
 * @author Administrator
 */

public class StudentFormDialog extends javax.swing.JDialog {

    private Student student= null;
    
    // Getter for the student
    public Student getStudent(){
        return student;
    }
    /**
     * Creates new form StudentFormDialog
     */
    
    // Constructor 1: For ADDING new students
    public StudentFormDialog(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        populateComboBoxes();  // Add data to dropdowns
        
        FacultyCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Select Faculty --", "Engineering", "Science", "Arts" }));

        DepartmentCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Select Department --", "Computer Science", "Petroleum Engineering", "Physics" }));

        LevelCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Select Level --", "100", "200", "300" }));

        SessionCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Select Session --", "2024/2025", "2025/2026", "2026/2027" }));
        
    }
    
    // Constructor 2: For EDITING existing students
    public StudentFormDialog(java.awt.Frame parent, boolean modal, Student existingStudent) {
        super(parent, modal);
        initComponents();
        populateComboBoxes();  // Add data to dropdowns FIRST
        
        if (existingStudent != null) {
            this.student = existingStudent;
            
             // Now fill the form with existing data
            MatricNoTF.setText(existingStudent.getMatricNo());
            NameTF.setText(existingStudent.getName());
            FacultyCB.setSelectedItem(existingStudent.getFaculty());
            DepartmentCB.setSelectedItem(existingStudent.getDepartment());
            LevelCB.setSelectedItem(existingStudent.getLevel());
            SessionCB.setSelectedItem(existingStudent.getSession());
            setTitle("Edit Student");
        }
    }
    
    // NEW METHOD: Populate all ComboBoxes
    private void populateComboBoxes() {
        // Clear existing items (in case any exist)
        FacultyCB.removeAllItems();
        DepartmentCB.removeAllItems();
        LevelCB.removeAllItems();
        SessionCB.removeAllItems();
        
        // Add Faculty options
        FacultyCB.addItem("Engineering");
        FacultyCB.addItem("Science");
        FacultyCB.addItem("Arts");
        FacultyCB.addItem("Management");
        FacultyCB.addItem("Law");
        FacultyCB.addItem("Medicine");
        
        // Add Department options
        DepartmentCB.addItem("Computer Science");
        DepartmentCB.addItem("Petroleum Engineering");
        DepartmentCB.addItem("Electrical Engineering");
        DepartmentCB.addItem("Mechanical Engineering");
        DepartmentCB.addItem("Civil Engineering");
        DepartmentCB.addItem("Chemistry");
        DepartmentCB.addItem("Physics");
        DepartmentCB.addItem("Mathematics");
        
        // Add Level options
        LevelCB.addItem("100");
        LevelCB.addItem("200");
        LevelCB.addItem("300");
        LevelCB.addItem("400");
        LevelCB.addItem("500");
        
        // Add Session options
        SessionCB.addItem("2020/2021");
        SessionCB.addItem("2021/2022");
        SessionCB.addItem("2022/2023");
        SessionCB.addItem("2023/2024");
        SessionCB.addItem("2024/2025");
        SessionCB.addItem("2025/2026");
    }
    
    // UPDATED saveStudent method - handles both add and edit
    private void saveStudent() {
        String matricNo = MatricNoTF.getText().trim();
        String name = NameTF.getText().trim();
        String faculty = FacultyCB.getSelectedItem().toString();
        String department = DepartmentCB.getSelectedItem().toString();
        String level = LevelCB.getSelectedItem().toString();
        String session = SessionCB.getSelectedItem().toString();
        
        if (matricNo.isEmpty() || name.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Matric No and Name are required");
            return;
        }
        
        Studentsoft soft = new Studentsoft();
        
        // Check if we're editing or adding
        if (student != null && student.getId() > 0) {
            // EDIT MODE: Update existing student
            boolean updated = soft.updateStudentDetails(student.getId(), matricNo, name, faculty, department, level, session);
            if (updated) {
                student = new Student(student.getId(), matricNo, name, faculty, department, level, session);
                javax.swing.JOptionPane.showMessageDialog(this, "Student updated successfully!");
                this.dispose();
            } else {
                javax.swing.JOptionPane.showMessageDialog(this,
                    "Student update failed\nReason: " + soft.getLastErrorMessage());
            }
        } else {
            // ADD MODE: Create new student
            int newId = soft.addStudentDetails(matricNo, name, faculty, department, level, session);
            if (newId != -1) {
                student = new Student(newId, matricNo, name, faculty, department, level, session);
                javax.swing.JOptionPane.showMessageDialog(this, "Student added successfully!");
                this.dispose();
            } else {
                javax.swing.JOptionPane.showMessageDialog(this,
                    "Student details not added\nReason: " + soft.getLastErrorMessage());
            }
        }
    }

    
    private void saveStudent1() {
    String matricNo = MatricNoTF.getText().trim();
    String name = NameTF.getText().trim();
    String faculty = FacultyCB.getSelectedItem().toString();
    String department = DepartmentCB.getSelectedItem().toString();
    String level = LevelCB.getSelectedItem().toString();
    String session = SessionCB.getSelectedItem().toString();

    if (matricNo.isEmpty() || name.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Matric No and Name are required");
        return;
    }

    Studentsoft soft = new Studentsoft();
    int newId = soft.addStudentDetails(matricNo, name, faculty, department, level, session);

    if (newId != -1) {
        // ✅ Use DB id, not 0
        student = new Student(newId, matricNo, name, faculty, department, level, session);
        javax.swing.JOptionPane.showMessageDialog(this, "Student added successfully!");
        this.dispose();
    } else {
        javax.swing.JOptionPane.showMessageDialog(this,
            "Student details not added\nReason: " + soft.getLastErrorMessage());
    }
}

//    private void Studentsave() {
//    String matricNo = MatricNoTF.getText().trim();
//    String name = NameTF.getText().trim();
//    String faculty = FacultyCB.getSelectedItem().toString();
//    String department = DepartmentCB.getSelectedItem().toString();
//    String level = LevelCB.getSelectedItem().toString();
//    String session = SessionCB.getSelectedItem().toString();
//
//    if (matricNo.isEmpty() || name.isEmpty()) {
//        javax.swing.JOptionPane.showMessageDialog(this, "Matric No and Name are required");
//        return;
//    }
//
//    Studentsoft soft = new Studentsoft();
//
//    // ✅ Option 1: Use boolean version (recommended)
//    boolean success = soft.addStudentDetails(matricNo, name, faculty, department, level, session);
//
//    if (success) {
//        javax.swing.JOptionPane.showMessageDialog(this, "Student details are successfully added");
//        student = new Student(0, matricNo, name, faculty, department, level, session);
//        this.dispose();
//    } else {
//        javax.swing.JOptionPane.showMessageDialog(this, "Student details not added");
//    }
//
//    // ✅ Option 2: Use ternary version
//    // String message = soft.addStudentDetailsString_Ternary(matricNo, name, faculty, department, level, session);
//    // javax.swing.JOptionPane.showMessageDialog(this, message);
//    // if (message.equals("Student details are successfully added")) {
//    //     student = new Student(0, matricNo, name, faculty, department, level, session);
//    //     this.dispose();
//    // }
//
//    // ✅ Option 3: Use if-else version
//    // String message = soft.addStudentDetailsString_IfElse(matricNo, name, faculty, department, level, session);
//    // javax.swing.JOptionPane.showMessageDialog(this, message);
//    // if (message.equals("Student details are successfully added")) {
//    //     student = new Student(0, matricNo, name, faculty, department, level, session);
//    //     this.dispose();
//    // }
//}

    
//    private void saveStudentString (){
//       String matricNo = MatricNoTF.getText().trim();
//        String name = NameTF.getText().trim();
//        String faculty = FacultyCB.getSelectedItem().toString();
//        String department = DepartmentCB.getSelectedItem().toString();
//        String level = LevelCB.getSelectedItem().toString();
//        String session = SessionCB.getSelectedItem().toString();
//        
//        if (matricNo.isEmpty() || name.isEmpty()){
//            javax.swing.JOptionPane.showMessageDialog(this, "Matric No and Name are required");  
//            return;
//        }
//        
//        //create student with ID= 0 for now; main frame will set the real id
//        Studentsoft soft = new Studentsoft();
//        soft.addStudentDetailsString (matricNo, name, faculty, department, level, session);
//        
//        student = new Student (0, matricNo,name,FacultyCB.getSelectedItem().toString(),
//                DepartmentCB.getSelectedItem().toString(),LevelCB.getSelectedItem().toString(),
//                SessionCB.getSelectedItem().toString());
//        
//        this.dispose();
//    }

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
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        MatricNoTF = new javax.swing.JTextField();
        NameTF = new javax.swing.JTextField();
        FacultyCB = new javax.swing.JComboBox<>();
        DepartmentCB = new javax.swing.JComboBox<>();
        LevelCB = new javax.swing.JComboBox<>();
        SessionCB = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        btnSave = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setForeground(new java.awt.Color(204, 204, 204));

        jLabel1.setText("Matric. No:");

        jLabel2.setText("Name:");

        jLabel3.setText("Faculty");

        jLabel4.setText("Department");

        jLabel5.setText("Level");

        jLabel6.setText("Session");

        FacultyCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        FacultyCB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FacultyCBActionPerformed(evt);
            }
        });

        DepartmentCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        LevelCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        SessionCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnSave.setText("Save");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });
        jPanel2.add(btnSave);

        btnClear.setText("Clear");
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });
        jPanel2.add(btnClear);

        btnCancel.setText("Cancel");
        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelActionPerformed(evt);
            }
        });
        jPanel2.add(btnCancel);

        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("Add / Edit Student");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(DepartmentCB, 0, 239, Short.MAX_VALUE)
                            .addComponent(MatricNoTF)
                            .addComponent(NameTF)
                            .addComponent(FacultyCB, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(LevelCB, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(SessionCB, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(105, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(96, 96, 96))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(MatricNoTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(NameTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(FacultyCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(DepartmentCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(LevelCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(SessionCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(71, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        // TODO add your handling code here:
        student = null;
        this.dispose();
    }//GEN-LAST:event_btnCancelActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        // TODO add your handling code here:
        saveStudent ();
    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        // TODO add your handling code here:
        MatricNoTF.setText("");
        NameTF.setText("");
        FacultyCB.setSelectedIndex(0);
        DepartmentCB.setSelectedIndex(0);
        LevelCB.setSelectedIndex(0);
        SessionCB.setSelectedIndex(0);
    }//GEN-LAST:event_btnClearActionPerformed

    private void FacultyCBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FacultyCBActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_FacultyCBActionPerformed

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
            java.util.logging.Logger.getLogger(StudentFormDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(StudentFormDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(StudentFormDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(StudentFormDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                StudentFormDialog dialog = new StudentFormDialog(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> DepartmentCB;
    private javax.swing.JComboBox<String> FacultyCB;
    private javax.swing.JComboBox<String> LevelCB;
    private javax.swing.JTextField MatricNoTF;
    private javax.swing.JTextField NameTF;
    private javax.swing.JComboBox<String> SessionCB;
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnSave;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
