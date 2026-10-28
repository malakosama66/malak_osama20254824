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

    public static double getDouble(Scanner s, String prompt) {
        System.out.print(prompt);
        return s.nextDouble();
    }

    public static double celsiusToFahrenheit(double c) {
        return c * 9.0 / 5.0 + 32;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double celsius = getDouble(input, "Enter temperature in Celsius: ");

        double fahrenheit = celsiusToFahrenheit(celsius);

        System.out.printf("Fahrenheit = %.2f", fahrenheit);
    }
}


