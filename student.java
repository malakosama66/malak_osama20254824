/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication90;

/**
 *
 * @author STUDENT
 */


    
    
    
    
class Student {
  
    private int studentId;
    private String studentName;

    private static int studentCount = 0;

    public Student(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        studentCount++;
    }
    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public static int getStudentCount() {
        return studentCount;
    }

    public void displayInfo() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("--------------------");
    }
}

public class student {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Ahmed");
        Student s2 = new Student(102, "Sara");
        Student s3 = new Student(103, "Omar");
        Student s4 = new Student(104, "Mona");

        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();
        s4.displayInfo();

        System.out.println("Total Students: "
                + Student.getStudentCount());
    }
}







