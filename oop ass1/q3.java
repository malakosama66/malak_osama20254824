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
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter three scores: ");
            int score1 = input.nextInt();
            int score2 = input.nextInt();
            int score3 = input.nextInt();
            
            double average = (score1 + score2 + score3) / 3.0;
            
            long roundedAverage = Math.round(average);
            double roundedDecimal = Math.round(average * 100.0) / 100.0;
            System.out.println(roundedAverage);
            System.out.println(roundedDecimal);
        }
    }
}