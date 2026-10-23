/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Malak Osama
 */

   import java.util.Scanner;

public class q4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int largest = 0;
        int smallest = 1000000;
        int sum = 0;
        int count = 0;

        System.out.print("Enter a number (0 to stop): ");
        int number = input.nextInt();

        while (number != 0) {
            if (number > largest) {
                largest = number;
            }
            if (number < smallest) {
                smallest = number;
            }
            sum = sum + number;
            count = count + 1;

            System.out.print("Enter a number (0 to stop): ");
            number = input.nextInt();
        }

        if (count == 0) {
            System.out.println("No numbers entered.");
        } else {
            double average = (double) sum / count;
            System.out.println("Largest: " + largest);
            System.out.println("Smallest: " + smallest);
            System.out.println("Average: " + average);
        }
    }
} 

