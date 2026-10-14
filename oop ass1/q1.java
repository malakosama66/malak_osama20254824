/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Malak Osama
 */
import java.util.Scanner;

public class q1 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the radius: ");
            double radius = scanner.nextDouble();

            
            double area = Math.PI * Math.pow(radius, 2);
            double circumference = 2 * Math.PI * radius;

            
            double roundedArea = Math.round(area * 100.0) / 100.0;
            double roundedCircumference = Math.round(circumference * 100.0) / 100.0;

            System.out.println("Area = " + roundedArea);
            System.out.println("Circumference = " + roundedCircumference);
        }
    }
}