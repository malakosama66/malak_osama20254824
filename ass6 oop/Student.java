/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Malak Osama
 */

public class Student {

   
    private String studentID;
    private String studentName;
    private double GPA;

    public Student(String studentID, String studentName, double GPA) {
        this.studentID = studentID;
        this.studentName = studentName;
        this.GPA = GPA;
    }

    public Student() {
        this.studentID = "000";
        this.studentName = "Unknown";
        this.GPA = 0.0;
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public double getGPA() {
        return GPA;
    }

    public void setGPA(double GPA) {
        this.GPA = GPA;
    }

    public boolean isHonorStudent() {
        return GPA >= 3.5;
    }

    public static void main(String[] args) {

        Student student1 = new Student("S101", "Ahmed", 3.6);

        Student student2 = new Student();

        student2.setGPA(3.8);

        
        System.out.println("Student 1 Information:");
        System.out.println("ID: " + student1.getStudentID());
        System.out.println("Name: " + student1.getStudentName());
        System.out.println("GPA: " + student1.getGPA());
        System.out.println("Honor Student? " + student1.isHonorStudent());

        System.out.println();

        System.out.println("Student 2 Information:");
        System.out.println("ID: " + student2.getStudentID());
        System.out.println("Name: " + student2.getStudentName());
        System.out.println("GPA: " + student2.getGPA());
        System.out.println("Honor Student? " + student2.isHonorStudent());
    }
}