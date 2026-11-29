/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication79;




class Employee {

    protected String Name;
    protected double Salary;

    public Employee(String Name, double Salary) {
        this.Name = Name;
        this.Salary = Salary;
    }

    protected void displayInfo() {
        System.out.println("Name: " + Name);
        System.out.println("Salary: " + Salary);
    }
}


class Manager extends Employee {

    private String department;

    public Manager(String Name, double Salary, String department) {
        super(Name, Salary);
        this.department = department;
    }

    @Override
    public void displayInfo() {
        System.out.println("Manager Information:");
        System.out.println("Name: " + Name);
        System.out.println("Salary: " + Salary);
        System.out.println("Department: " + department);
    }

    public String getDepartment() {
        return department;
    }
}

public class Main {

    public static void main(String[] args) {

        Employee emp = new Manager("Ahmed", 15000, "IT");

        emp.displayInfo();

        if (emp instanceof Manager) {

            Manager mgr = (Manager) emp;

            System.out.println("Department using getter: "
                    + mgr.getDepartment());
        }
    }
}