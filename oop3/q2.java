/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Malak Osama
 */

import java.util.Scanner;

public class q2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); {
            System.out.print("Enter a positive integer n: ");
            int n = input.nextInt();
            
            if (n <= 0) {
                System.out.println("Please enter a positive integer.");
            } else {
                int original = n;
                int sum = 0;
                
                while (n > 0) {
                    sum += n % 10;  
                    n /= 10;       
                }
                
                System.out.println("Sum of the digits of " + original + " is: " + sum);
            }
        }
    }
}