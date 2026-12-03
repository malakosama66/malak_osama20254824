/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication200;

/**
 *
 * @author STUDENT
 */



class Vehicle {
    protected String brand;

    public Vehicle(String brand) {
        this.brand = brand;
    }

    public String getSpecs() {
        return "Brand: " + brand;
    }
}

class Car extends Vehicle {
    private int numDoors;

    public Car(String brand, int numDoors) {
        super(brand);
        this.numDoors = numDoors;
    }

    @Override
    public String getSpecs() {
        return super.getSpecs() + ", Number of Doors: " + numDoors;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (!(o instanceof Car))
            return false;

        Car other = (Car) o;

        return brand.equals(other.brand)
                && numDoors == other.numDoors;
    }

    public int getNumDoors() {
        return numDoors;
    }
}

class Bicycle extends Vehicle {
    private boolean hasBasket;

    public Bicycle(String brand, boolean hasBasket) {
        super(brand);
        this.hasBasket = hasBasket;
    }

    public boolean isHasBasket() {
        return hasBasket;
    }

    @Override
    public String getSpecs() {
        return super.getSpecs() + ", Has Basket: " + hasBasket;
    }
}

public class Main {

    public static void inspectVehicle(Vehicle v) {

        System.out.println(v.getSpecs());

        if (v instanceof Car) {
            Car c = (Car) v;
            System.out.println("Number of Doors: " + c.getNumDoors());

        } else if (v instanceof Bicycle) {
            Bicycle b = (Bicycle) v;
            System.out.println("Has Basket: " + b.isHasBasket());

        } else {
            System.out.println("Unknown vehicle type");
        }
    }

    public static void main(String[] args) {

        Car car1 = new Car("Toyota", 4);
        Car car2 = new Car("Toyota", 4);
        Car car3 = new Car("BMW", 2);

        Bicycle bike = new Bicycle("Giant", true);

        // Inspect vehicles
        inspectVehicle(car1);
        inspectVehicle(bike);

        // Compare using == and equals()
        System.out.println("\nComparing Cars:");

        System.out.println("car1 == car2: " + (car1 == car2));
        System.out.println("car1.equals(car2): " + car1.equals(car2));

        System.out.println("car1 == car3: " + (car1 == car3));
        System.out.println("car1.equals(car3): " + car1.equals(car3));
    }
}

