/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Malak Osama
 */

import java.util.Scanner;

public class q3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); {
            System.out.print("Enter n: ");
            int n = input.nextInt();
            
            for (int i = 1; i <= n; i++) {
                
                for (int j = 1; j <= n - i; j++) {
                    System.out.print(" ");
                }
                
                for (int k = 1; k <= i; k++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
}