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
public class Student {
    private int id;
    private String matricNo;
    private String name;
    private String faculty;
    private String department;
    private String level;
    private String session;

    // Constructor
    public Student(int id, String matricNo, String name,
                   String faculty, String department,
                   String level, String session) {
        this.id = id;
        this.matricNo = matricNo;
        this.name = name;
        this.faculty = faculty;
        this.department = department;
        this.level = level;
        this.session = session;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getMatricNo() {
        return matricNo;
    }

    public String getName() {
        return name;
    }

    public String getFaculty() {
        return faculty;
    }

    public String getDepartment() {
        return department;
    }

    public String getLevel() {
        return level;
    }

    public String getSession() {
        return session;
    }

    // Setters (optional, if you want editing)
    public void setId(int id) {
        this.id = id;
    }

    public void setMatricNo(String matricNo) {
        this.matricNo = matricNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public void setSession(String session) {
        this.session = session;
    }

    // For debugging
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", matricNo='" + matricNo + '\'' +
                ", name='" + name + '\'' +
                ", faculty='" + faculty + '\'' +
                ", department='" + department + '\'' +
                ", level='" + level + '\'' +
                ", session='" + session + '\'' +
                '}';
    }
}
