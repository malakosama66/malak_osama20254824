/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sheetpractical7;

/**
 *
 * @author Malak Osama
 */




import java.util.Scanner;

class Student {

    private String studentName;
    private String studentID;
    private double grade;

    public Student() {
        this.studentName = "";
        this.studentID = "";
        this.grade = 0.0;
    }

    public Student(String studentName, String studentID, double grade) {
        this.studentName = studentName;
        this.studentID = studentID;
        this.grade = grade;
    }

    public void updateGrade(double newGrade) {
        this.grade = newGrade;
    }

    public boolean isPassed() {
        return this.grade >= 50.0;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getStudentID() {
        return studentID;
    }

    public double getGrade() {
        return grade;
    }
}

public class q2 {

    public static void main(String[] args) {
       Scanner in = new Scanner(System.in); {
            System.out.print("Enter the number of students: ");
            int n = in.nextInt();
            in.nextLine();
            
            Student[] students = new Student[n];
            
            for (int i = 0; i < n; i++) {
                System.out.println("\nStudent " + i + ":");
                System.out.print("Enter name: ");
                String name = in.nextLine();
                System.out.print("Enter ID: ");
                String id = in.nextLine();
                System.out.print("Enter grade: ");
                double grade = in.nextDouble();
                in.nextLine();
                
                students[i] = new Student(name, id, grade);
            }
            
            System.out.print("\nEnter the index of the student to update (0 to " + (n - 1) + "): ");
            int index = in.nextInt();
            
            if (index >= 0 && index < n) {
                System.out.print("Enter the new grade: ");
                double newGrade = in.nextDouble();
                students[index].updateGrade(newGrade);
            } else {
                System.out.println("Invalid index. No grade was updated.");
            }
            
            System.out.println("\n--- Students Information ---");
            for (int i = 0; i < n; i++) {
                System.out.println("Student " + i + ":");
                System.out.println("  Name: " + students[i].getStudentName());
                System.out.println("  ID: " + students[i].getStudentID());
                System.out.println("  Grade: " + students[i].getGrade());
                System.out.println("  Status: " + (students[i].isPassed() ? "Passed" : "Failed"));
            }
        }
    }
}