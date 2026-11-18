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

public class q2 {
    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {
            char[][] board = new char[3][3];
            
            
            System.out.println("Enter 9 cells (X or O), row by row:");
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    board[i][j] = in.next().charAt(0);
                }
            }
            
            System.out.println("Board:");
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print(board[i][j]);
                    if (j < 2) {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
            
            int xCount = 0;
            int oCount = 0;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == 'X') {
                        xCount++;
                    } else if (board[i][j] == 'O') {
                        oCount++;
                    }
                }
            }
            System.out.println("X count: " + xCount);
            System.out.println("O count: " + oCount);
            
            boolean fullXRow = false;
            for (int i = 0; i < 3; i++) {
                if (board[i][0] == 'X' && board[i][1] == 'X' && board[i][2] == 'X') {
                    fullXRow = true;
                }
            }
            if (fullXRow) {
                System.out.println("X has a full row");
            } else {
                System.out.println("No full X row");
            }
        }
    }
}