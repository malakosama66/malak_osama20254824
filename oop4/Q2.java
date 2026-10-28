/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Malak Osama
 */

    
import java.util.Scanner;

public class Q2 {

    public static double coneVolume(double dValue, double hValue) {
        double r = dValue / 2.0;                 
        return (1.0 / 3.0) * Math.PI * r * r * hValue;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the diameter of the base: ");
            double d = scanner.nextDouble();
            
            System.out.print("Enter the height: ");
            double h = scanner.nextDouble();
            
            System.out.printf("Volume:"+String.format("%.2f",coneVolume(d, h)));
        }
    }
}
