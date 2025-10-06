package studentmanagementsystem;

import java.sql.*;
import java.util.*;

public class Studentsoft {
    
    private Statement statement;
    private Connector dbconnector;
    private String lastErrorMessage = "";
    
    public Studentsoft() {
        dbconnector = new Connector();
        dbconnector.databaseConnect();
    }

    // -------------------------
    // INSERT STUDENT
    // -------------------------
    
   public int addStudentDetails(String matric, String name, String faculty,
                             String department, String level, String session) {
    int generatedId = -1;  // default, means failure

    try {
        // 1. Create a statement object, but allow it to return generated keys
        statement = dbconnector.dbconn.createStatement();

        // 2. Build SQL insert query
        String query = "INSERT INTO student_data_table (MATRIC, NAME, FACULTY, DEPARTMENT, LEVEL, SESSION) " +
                       "VALUES('" + matric + "','" + name + "','" + faculty + "','" +
                       department + "','" + level + "','" + session + "')";

        // 3. Execute insert, request MySQL to return the new ID
        int result = statement.executeUpdate(query, Statement.RETURN_GENERATED_KEYS);

        // 4. If insert worked (result > 0), fetch the auto-generated key
        if (result > 0) {
            ResultSet rs = statement.getGeneratedKeys();  // get keys from DB
            if (rs.next()) {
                generatedId = rs.getInt(1);  // ✅ first column = new auto_id
            }
        } else {
            lastErrorMessage = "Insert returned 0 rows affected.";
        }

        statement.close();

    } catch (SQLException sqlex) {
        lastErrorMessage = sqlex.getMessage();  // store error for later
    }

    return generatedId;  // return the new id, or -1 if failed
}

   // Delete ALL archived students permanently
public boolean deleteAllArchivedStudents() {
    try {
        statement = dbconnector.dbconn.createStatement();
        
        // Permanently delete everything from archive
        String deleteQuery = "DELETE FROM archived_students";
        statement.executeUpdate(deleteQuery);
        
        // Optional: Reset auto-increment for archive table
        // String resetQuery = "ALTER TABLE archived_students AUTO_INCREMENT = 1";
        // statement.executeUpdate(resetQuery);
        
        statement.close();
        return true;
        
    } catch (SQLException sqlex) {
        lastErrorMessage = sqlex.getMessage();
        return false;
    }
}


//    public boolean addStudentDetails(String matric, String name, String faculty,
//                                     String department, String level, String session) {
//        try {
//            statement = dbconnector.dbconn.createStatement();
//            String query = "INSERT INTO student_data_table (MATRIC, NAME, FACULTY, DEPARTMENT, LEVEL, SESSION) " +
//                           "VALUES('" + matric + "','" + name + "','" + faculty + "','" +
//                           department + "','" + level + "','" + session + "')";
//            
//            System.out.println("QUERY = " + query);
//            
//            int result = statement.executeUpdate(query);
//            statement.close();
////            return result > 0;
//            
//            if (result > 0) {
//                return true;  // ✅ insertion success
//            } else {
//                lastErrorMessage = "Insert returned 0 rows affected.";
//                return false;
//            }
//            
//        } catch (SQLException sqlex) {
//              lastErrorMessage = sqlex.getMessage();  // ✅ store exact DB error
//            return false;
//            
//        }
//    }

    
    // ✅ Version 2: Using normal if-else
//    public String addStudentDetailsString_IfElse(String matric, String name, String faculty,
//                                                 String department, String level, String session) {
//        if (addStudentDetails(matric, name, faculty, department, level, session)) {
//            return "Student details are successfully added";
//        } else {
//            return "Student details not added";
//        }
//    }
//    
    

    // -------------------------
    // UPDATE STUDENT
    // -------------------------
    public boolean updateStudentDetails(int id, String matric, String name, String faculty,
                                        String department, String level, String session) {
        try {
            statement = dbconnector.dbconn.createStatement();
            String query = "UPDATE student_data_table SET " +
                           "MATRIC='" + matric + "', " +
                           "NAME='" + name + "', " +
                           "FACULTY='" + faculty + "', " +
                           "DEPARTMENT='" + department + "', " +
                           "LEVEL='" + level + "', " +
                           "SESSION='" + session + "' " +
                           "WHERE ID=" + id;
            int result = statement.executeUpdate(query);
            statement.close();
            return result > 0;
        } catch (SQLException sqlex) {
            sqlex.printStackTrace();
            return false;
        }
    }

    public String updateStudentDetailsString(int id, String matric, String name, String faculty,
                                             String department, String level, String session) {
        return updateStudentDetails(id, matric, name, faculty, department, level, session)
               ? "Student details successfully updated"
               : "Student details not updated";
    }

    // -------------------------
    // DELETE STUDENT
    // -------------------------
    public boolean deleteStudent1(int id) {
        try {
            statement = dbconnector.dbconn.createStatement();
            String query = "DELETE FROM student_data_table WHERE ID=" + id;
            int result = statement.executeUpdate(query);
            statement.close();
            return result > 0;
        } catch (SQLException sqlex) {
            sqlex.printStackTrace();
            return false;
        }
    }

    public String deleteStudentString(int id) {
        return deleteStudent(id)
               ? "Student deleted successfully"
               : "Failed to delete student";
    }

    // -------------------------
    // SELECT STUDENTS (READ)
    // -------------------------
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        try {
            statement = dbconnector.dbconn.createStatement();
            String query = "SELECT * FROM student_data_table";
            ResultSet rs = statement.executeQuery(query);
            
            while (rs.next()) {
                Student student = new Student(
                        rs.getInt("ID"),
                        rs.getString("MATRIC"),
                        rs.getString("NAME"),
                        rs.getString("FACULTY"),
                        rs.getString("DEPARTMENT"),
                        rs.getString("LEVEL"),
                        rs.getString("SESSION")
                );
                students.add(student);
            }
            rs.close();
            statement.close();
        } catch (SQLException sqlex) {
            sqlex.printStackTrace();
        }
        return students;
    }

    public String getAllStudentsString() {
        List<Student> students = getAllStudents();
        if (students.isEmpty()) {
            return "No students found in database.";
        }
        StringBuilder sb = new StringBuilder("Student Records:\n");
        for (Student s : students) {
            sb.append("ID: ").append(s.getId())
              .append(", Matric: ").append(s.getMatricNo())
              .append(", Name: ").append(s.getName())
              .append(", Faculty: ").append(s.getFaculty())
              .append(", Department: ").append(s.getDepartment())
              .append(", Level: ").append(s.getLevel())
              .append(", Session: ").append(s.getSession())
              .append("\n");
        }
        return sb.toString();
    }
    
     public String getLastErrorMessage() {
        return lastErrorMessage;
    }
     
     
     // 1. Clear all students (move to archive)
public boolean clearAllStudents() {
    try {
        statement = dbconnector.dbconn.createStatement();
        
        String archiveQuery = "INSERT INTO archived_students (id, matric_no, name, faculty, department, level, session) " +
                            "SELECT id, MATRIC, NAME, FACULTY, DEPARTMENT, LEVEL, SESSION FROM student_data_table";
        statement.executeUpdate(archiveQuery);
        
        String deleteQuery = "DELETE FROM student_data_table";
        statement.executeUpdate(deleteQuery);
        
        statement.close();
        return true;
        
    } catch (SQLException sqlex) {
        lastErrorMessage = sqlex.getMessage();
        return false;
    }
}

// 2. Delete single student (move to archive)
    public boolean deleteStudent(int id) {
    try {
        statement = dbconnector.dbconn.createStatement();
        
        String archiveQuery = "INSERT INTO archived_students (id, matric_no, name, faculty, department, level, session) " +
                            "SELECT id, MATRIC, NAME, FACULTY, DEPARTMENT, LEVEL, SESSION " +
                            "FROM student_data_table WHERE id = " + id;
        statement.executeUpdate(archiveQuery);
        
        String deleteQuery = "DELETE FROM student_data_table WHERE id = " + id;
        int result = statement.executeUpdate(deleteQuery);
        
        statement.close();
        return result > 0;
        
    } catch (SQLException sqlex) {
        lastErrorMessage = sqlex.getMessage();
        return false;
    }
}

// 3. Get archived students
public java.util.List<Student> getArchivedStudents() {
    java.util.List<Student> archivedList = new java.util.ArrayList<>();
    
    try {
        statement = dbconnector.dbconn.createStatement();
        String query = "SELECT * FROM archived_students ORDER BY deleted_date DESC";
        ResultSet rs = statement.executeQuery(query);
        
        while (rs.next()) {
            Student student = new Student(
                rs.getInt("id"),
                rs.getString("matric_no"),
                rs.getString("name"),
                rs.getString("faculty"),
                rs.getString("department"),
                rs.getString("level"),
                rs.getString("session")
            );
            archivedList.add(student);
        }
        
        rs.close();
        statement.close();
        
    } catch (SQLException sqlex) {
        lastErrorMessage = sqlex.getMessage();
    }
    
    return archivedList;
}

// 4. Restore student
public boolean restoreStudent(int id) {
    try {
        statement = dbconnector.dbconn.createStatement();
        
        String restoreQuery = "INSERT INTO student_data_table (id, MATRIC, NAME, FACULTY, DEPARTMENT, LEVEL, SESSION) " +
                            "SELECT id, matric_no, name, faculty, department, level, session " +
                            "FROM archived_students WHERE id = " + id;
        statement.executeUpdate(restoreQuery);
        
        String deleteQuery = "DELETE FROM archived_students WHERE id = " + id;
        statement.executeUpdate(deleteQuery);
        
        statement.close();
        return true;
        
    } catch (SQLException sqlex) {
        lastErrorMessage = sqlex.getMessage();
        return false;
    }
}

// 5. Forever delete
public boolean foreverDeleteStudent(int id) {
    try {
        statement = dbconnector.dbconn.createStatement();
        
        String deleteQuery = "DELETE FROM archived_students WHERE id = " + id;
        int result = statement.executeUpdate(deleteQuery);
        
        statement.close();
        return result > 0;
        
    } catch (SQLException sqlex) {
        lastErrorMessage = sqlex.getMessage();
        return false;
    }
}

// Get all archived students
//public java.util.List<Student> getArchivedStudents() {
//    java.util.List<Student> archivedList = new java.util.ArrayList<>();
//    
//    try {
//        statement = dbconnector.dbconn.createStatement();
//        String query = "SELECT * FROM archived_students ORDER BY deleted_date DESC";
//        ResultSet rs = statement.executeQuery(query);
//        
//        while (rs.next()) {
//            Student student = new Student(
//                rs.getInt("id"),
//                rs.getString("matric_no"),
//                rs.getString("name"),
//                rs.getString("faculty"),
//                rs.getString("department"),
//                rs.getString("level"),
//                rs.getString("session")
//            );
//            archivedList.add(student);
//        }
//        
//        rs.close();
//        statement.close();
//        
//    } catch (SQLException sqlex) {
//        lastErrorMessage = sqlex.getMessage();
//    }
//    
//    return archivedList;
//}
//
//// Restore student from archive
//public boolean restoreStudent(int id) {
//    try {
//        statement = dbconnector.dbconn.createStatement();
//        
//        // Copy back to main table
//        String restoreQuery = "INSERT INTO student_data_table (id, MATRIC, NAME, FACULTY, DEPARTMENT, LEVEL, SESSION) " +
//                            "SELECT id, matric_no, name, faculty, department, level, session " +
//                            "FROM archived_students WHERE id = " + id;
//        statement.executeUpdate(restoreQuery);
//        
//        // Remove from archive
//        String deleteQuery = "DELETE FROM archived_students WHERE id = " + id;
//        statement.executeUpdate(deleteQuery);
//        
//        statement.close();
//        return true;
//        
//    } catch (SQLException sqlex) {
//        lastErrorMessage = sqlex.getMessage();
//        return false;
//    }
//}
//
//// Delete one student forever
//public boolean foreverDeleteStudent(int id) {
//    try {
//        statement = dbconnector.dbconn.createStatement();
//        
//        String deleteQuery = "DELETE FROM archived_students WHERE id = " + id;
//        int result = statement.executeUpdate(deleteQuery);
//        
//        statement.close();
//        return result > 0;
//        
//    } catch (SQLException sqlex) {
//        lastErrorMessage = sqlex.getMessage();
//        return false;
//    }
//}
//
//// Delete all archived students forever
//public boolean deleteAllArchivedStudents() {
//    try {
//        statement = dbconnector.dbconn.createStatement();
//        
//        String deleteQuery = "DELETE FROM archived_students";
//        statement.executeUpdate(deleteQuery);
//        
//        statement.close();
//        return true;
//        
//    } catch (SQLException sqlex) {
//        lastErrorMessage = sqlex.getMessage();
//        return false;
//    }
//}



     
     // Clear all students from database and reset auto-increment
    
//    public boolean clearAllStudents() {

//    try {
//        // Create statement object
//        statement = dbconnector.dbconn.createStatement();
//        
//        // Delete all records
//        String deleteQuery = "DELETE FROM student_data_table";
//        statement.executeUpdate(deleteQuery);
//        
//        // Reset auto-increment (for MySQL)
//        String resetQuery = "ALTER TABLE student_data_table AUTO_INCREMENT = 1";
//        statement.executeUpdate(resetQuery);
//        
//        statement.close();
//        
//        return true;
//        
//    } catch (SQLException sqlex) {
//        lastErrorMessage = sqlex.getMessage();
//        return false;
//    }
//}


}

//public String addStudentDetailsString(String matric, String name, String faculty,
//                                          String department, String level, String session) {
//        return addStudentDetails(matric, name, faculty, department, level, session)
//               ? "Student details are successfully added"
//               : "Student details not added";
//    }
//    
//    // ✅ Version 1: Using ternary operator
//    public String addStudentDetailsString_Ternary(String matric, String name, String faculty,
//                                                  String department, String level, String session) {
//        return addStudentDetails(matric, name, faculty, department, level, session)
//                ? "Student details are successfully added"
//                : "Student details not added";
//    }

//    private void saveStudent() {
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
//    // create Studentsoft object
//    Studentsoft soft = new Studentsoft();
//
//    // ✅ Call the boolean version directly
//    boolean success = soft.addStudentDetails(matricNo, name, faculty, department, level, session);
//
//    if (success) {
//        // show success message
//        javax.swing.JOptionPane.showMessageDialog(this, "Student details are successfully added");
//
//        // create student object only if DB insert worked
//        student = new Student(0, matricNo, name, faculty, department, level, session);
//
//        this.dispose(); // close dialog
//    } else {
//        // show failure message
//        javax.swing.JOptionPane.showMessageDialog(this, "Student details not added");
//    }
//}