/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication106;
import java.util.Scanner;
/**
 *
 * @author STUDENT
 */
public class JavaApplication106 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        
        Scanner input=new Scanner (System.in);
        int[] sales= new int[7];
        int total=0;
        int count=0;
        System.out.println("Enter sales");
        for( int i=0; i<7; i++){
        sales[i]= input.nextInt();
         total = total+ sales [i];
         if ( sales[i]>20){
             count++;
             
         }
        }
         double average = Math.round(total/7.0);
        
        System.out.println("total "+ total);
        System.out.println("days "+ count);
        System.out.println("average "+average );
    }
    
}
