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

    public static double average(int a, int b) {
        return (a + b) / 2.0;
    }

    public static double average(int a, int b, int c) {
        return (a + b + c) / 3.0;
    }

    public static double average(double a, double b) {
        return (a + b) / 2.0;
    }

    public static void main(String[] args) {

        System.out.println(average(4, 7));
        System.out.println(average(2, 4, 9));
        System.out.println(average(2.5, 3.5));

    }

    /*
    We cannot declare double average(int x, int y)
    because it has the same parameter types as average(int a, int b).
    Java does not allow overloading by return type only.
    */
}
