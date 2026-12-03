/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author STUDENT
 */

class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double calculatePay() {
        return baseSalary;
    }

    public double calculatePay(double bonus) {
        return baseSalary + bonus;
    }

    public String getDetails() {
        return "Name: " + name + ", Base Salary: " + baseSalary;
    }
}

class Manager extends Employee {
    private String department;
    private double bonus;

    public Manager(String name, double baseSalary,
                   String department, double bonus) {
        super(name, baseSalary);
        this.department = department;
        this.bonus = bonus;
    }

    @Override
    public double calculatePay() {
        return baseSalary + bonus;
    }

    @Override
    public String getDetails() {
        return super.getDetails()
                + ", Department: " + department
                + ", Bonus: " + bonus;
    }

    public String getDepartment() {
        return department;
    }
}

class Developer extends Employee {
    private String programmingLanguage;

    public Developer(String name, double baseSalary,
                     String programmingLanguage) {
        super(name, baseSalary);
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public double calculatePay() {
        return baseSalary * 1.10;
    }

    @Override
    public String getDetails() {
        return super.getDetails()
                + ", Programming Language: " + programmingLanguage;
    }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (!(o instanceof Developer))
            return false;

        Developer other = (Developer) o;

        return programmingLanguage.equals(other.programmingLanguage)
                && Double.compare(baseSalary, other.baseSalary) == 0;
    }
}

public class q2 {

    public static void processEmployee(Employee emp) {

        System.out.println(emp.getDetails());
        System.out.println("Pay: " + emp.calculatePay());

        if (emp instanceof Manager) {
            Manager m = (Manager) emp;

            System.out.println("Department: "
                    + m.getDepartment());

        } else if (emp instanceof Developer) {
            Developer d = (Developer) emp;

            System.out.println("Programming Language: "
                    + d.getProgrammingLanguage());
        }

        System.out.println("-------------------------");
    }

    public static void main(String[] args) {

        Employee emp = new Employee("Ahmed", 5000);

        Manager manager = new Manager(
                "Mohamed", 8000, "IT", 2000);

        Developer dev1 = new Developer(
                "Ali", 7000, "Java");

        Developer dev2 = new Developer(
                "Ali", 7000, "Java");

        processEmployee(emp);
        processEmployee(manager);
        processEmployee(dev1);

        System.out.println("Employee Pay with Bonus: "
                + emp.calculatePay(1000));

        System.out.println("\nComparing Developers:");

        System.out.println("dev1 == dev2: "
                + (dev1 == dev2));

        System.out.println("dev1.equals(dev2): "
                + dev1.equals(dev2));
    }
}
