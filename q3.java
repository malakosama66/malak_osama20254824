/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sheet5;

/**
 *
 * @author Malak Osama
 */


import java.util.Scanner;

public class q3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in); {
            char[][] grid = new char[3][4];
            
            System.out.println("Enter 3 words of exactly 4 lowercase letters:");
            for (int i = 0; i < 3; i++) {
                String word = in.next();
                for (int j = 0; j < 4; j++) {
                    grid[i][j] = word.charAt(j);
                }
            }
            
            System.out.println("Grid:");
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 4; j++) {
                    System.out.print(grid[i][j]);
                    if (j < 3) {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
            
            System.out.println("Columns as words:");
            for (int j = 0; j < 4; j++) {
                String colWord = "";
                for (int i = 0; i < 3; i++) {
                    colWord = colWord.concat(String.valueOf(grid[i][j]));
                }
                System.out.println(colWord);
            }
            
            int vowelCount = 0;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 4; j++) {
                    if ("aeiou".indexOf(grid[i][j]) != -1) {
                        vowelCount++;
                    }
                }
            }
            System.out.println("Number of vowels: " + vowelCount);
        }
    }
}