/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ass8;

/**
 *
 * @author Malak Osama
 */



class Employee {

    private int employeeId;
    private String name;
    private double basicSalary;

    public Employee(int employeeId, String name, double basicSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public double calculateSalary() {
        return basicSalary;
    }

    public double calculateSalary(double bonus) {
        return basicSalary + bonus;
    }

    public void displayInfo() {
        System.out.println("ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
    }

    @Override
    public String toString() {
        return "ID: " + employeeId + ", Name: " + name +
               ", Basic Salary: " + basicSalary;
    }
}

class Lecturer extends Employee {

    private final String specialization;
    private final int numberOfCourses;

    public Lecturer(int employeeId, String name, double basicSalary,
                    String specialization, int numberOfCourses) {
        super(employeeId, name, basicSalary);
        this.specialization = specialization;
        this.numberOfCourses = numberOfCourses;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + numberOfCourses * 1000;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Specialization: " + specialization);
        System.out.println("Number of Courses: " + numberOfCourses);
    }

    @Override
    public String toString() {
        return super.toString() +
               ", Specialization: " + specialization +
               ", Number of Courses: " + numberOfCourses;
    }
}

class AdministrativeEmployee extends Employee {

    private final String department;
    private final int workingHours;

    public AdministrativeEmployee(int employeeId, String name,
                                  double basicSalary, String department,
                                  int workingHours) {
        super(employeeId, name, basicSalary);
        this.department = department;
        this.workingHours = workingHours;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + workingHours * 50;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Department: " + department);
        System.out.println("Working Hours: " + workingHours);
    }

    @Override
    public String toString() {
        return super.toString() +
               ", Department: " + department +
               ", Working Hours: " + workingHours;
    }
}

public class Main {

    public static void main(String[] args) {

        Lecturer l1 = new Lecturer(101, "Ahmed", 5000,
                                   "Computer Science", 3);

        AdministrativeEmployee a1 =
                new AdministrativeEmployee(102, "Mona", 4000,
                                           "HR", 160);

        System.out.println("Lecturer Information:");
        l1.displayInfo();

        System.out.println("\nAdministrative Employee Information:");
        a1.displayInfo();

        System.out.println("\nLecturer Salary: " + l1.calculateSalary());
        System.out.println("Administrative Salary: " +
                           a1.calculateSalary());

        System.out.println("\nLecturer Salary with Bonus: " +
                           l1.calculateSalary(500));

        System.out.println("Administrative Salary with Bonus: " +
                           a1.calculateSalary(300));

        System.out.println("\nPrinting Objects:");
        System.out.println(l1);
        System.out.println(a1);

        Employee e1 = new Lecturer(103, "Ali", 6000,
                                   "Networks", 2);

        System.out.println("\nSalary using Employee reference: " +
                           e1.calculateSalary());
    }
}
