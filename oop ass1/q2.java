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
        try (Scanner input = new Scanner(System.in)) {
            final double TAX_RATE = 0.14;
            
            System.out.print("Enter unit price: ");
            double unitPrice = Double.parseDouble(input.next().replace(',', '.'));
            
            System.out.print("Enter quantity: ");
            int quantity = input.nextInt();
            
            double subtotal = unitPrice * quantity;
            double tax = subtotal * TAX_RATE;
            double total = subtotal + tax;
            
          
            System.out.println(subtotal);
            System.out.println(tax);
            System.out.println(total);
        }
    }
}
 
