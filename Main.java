/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author STUDENT
 */

class Vehicle {
    private String brand;
    private String model;
    private int year;

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double calculateRentalPrice(int days) {
        return days * 1000;
    }

    public double calculateRentalPrice(int days, double discount) {
        return calculateRentalPrice(days) -
                calculateRentalPrice(days) * discount / 100;
    }

    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }

    @Override
    public String toString() {
        return "Brand: " + brand + ", Model: " + model +
                ", Year: " + year;
    }
}

class Car extends Vehicle {
    private final int numberOfDoors;

    public Car(String brand, String model, int year, int numberOfDoors) {
        super(brand, model, year);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public double calculateRentalPrice(int days) {
        return days * 1000;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Number of Doors: " + numberOfDoors);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Number of Doors: " + numberOfDoors;
    }
}

class Motorcycle extends Vehicle {
    private final int engineCapacity;

    public Motorcycle(String brand, String model, int year, int engineCapacity) {
        super(brand, model, year);
        this.engineCapacity = engineCapacity;
    }

    @Override
    public double calculateRentalPrice(int days) {
        return days * 500;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Engine Capacity: " + engineCapacity);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Engine Capacity: " + engineCapacity;
    }
}

public class Main {
    public static void main(String[] args) {

        Car car = new Car("Toyota", "Corolla", 2024, 4);

        Motorcycle motorcycle =
                new Motorcycle("Honda", "CBR", 2023, 600);

        System.out.println("CAR DETAILS");
        car.displayDetails();

        System.out.println("MOTORCYCLE DETAILS");
        motorcycle.displayDetails();

        System.out.println("----------------");

        System.out.println("Car for 3 days: "
                + car.calculateRentalPrice(3));

        System.out.println("Motorcycle for 3 days: "
                + motorcycle.calculateRentalPrice(3));

        System.out.println("----------------");

        System.out.println("Car with discount: "
                + car.calculateRentalPrice(3, 10));

        System.out.println("Motorcycle with discount: "
                + motorcycle.calculateRentalPrice(3, 10));

        System.out.println("----------------");

        System.out.println(car);
        System.out.println(motorcycle);
    }
}
