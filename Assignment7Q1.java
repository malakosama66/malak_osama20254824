/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.assignment7q1;
import java.util.Scanner;
/**
 *
 * @author ahmed
 */
public class Assignment7Q1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // f) Read dimensions from the user
        System.out.print("Enter rectangle length: ");
        double length = scanner.nextDouble();

        System.out.print("Enter rectangle width: ");
        double width = scanner.nextDouble();

        // Create Rectangle object and display all information
        Rectangle rect = new Rectangle(length, width);

        System.out.println("\n--- Rectangle Information ---");
        System.out.println("Length: " + rect.getLength());
        System.out.println("Width: " + rect.getWidth());
        System.out.println("Area: " + rect.calculateArea());
        System.out.println("Is Square: " + rect.isSquare());
    }
}
    
