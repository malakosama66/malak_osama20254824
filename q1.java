/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sheet5;

     
    import java.util.Scanner;

public class q1 {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int[] nums = new int[6];
            
           
            System.out.println("Enter 6 integers:");
            for (int i = 0; i < nums.length; i++) {
                nums[i] = input.nextInt();
            }
     
            System.out.println("Numbers in reverse order:");
            for (int i = nums.length - 1; i >= 0; i--) {
                System.out.print(nums[i] + " ");
            }
            System.out.println();
            
            int evenSum = 0;
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] % 2 == 0) {
                    evenSum += nums[i];
                }
            }
            System.out.println("Sum of even numbers: " + evenSum);
                        int count = 0;
            for (int i = 1; i < nums.length; i++) {
                if (nums[i] > nums[0]) {
                    count++;
                }
            }
            System.out.println("Numbers greater than the first number: " + count);
        }
    }
}

