/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication38;

import java.util.Scanner;

/**
 *
 * @author STUDENT
 */
public class q4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
     
        Scanner input=new Scanner(System.in);
        System.out.print("enter a number:");
        int num=input.nextInt();
        int revers=0;
        while (num>0){
            int digit=num%10;
            revers=revers*10+digit;
            num=num/10;
            
        }
        System.out.println("revers="+revers);
    }
    
}
    
    

