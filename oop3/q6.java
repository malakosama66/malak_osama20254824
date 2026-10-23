/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Malak Osama
 */

import java.util.Scanner;

public class q6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); {
            System.out.print("Enter a positive integer n: ");
            int n = input.nextInt();
            
            if (n <= 0) {
                System.out.println("Please enter a positive integer.");
            } else {
                int sum = 0;
                
                
                for (int i = 1; i < n; i++) {
                    if (n % i == 0) {
                        sum += i;
                    }
                }
                
                if (sum == n) {
                    System.out.println(n + " is a perfect number.");
                } else {
                    System.out.println(n + " is not a perfect number.");
                }
            }
        }
    }
}