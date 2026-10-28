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

    public static String maskEmail(String email) {

        email = email.trim();

        int at = email.indexOf('@');

        if (at == -1) {
            return "Invalid Email";
        }

        String username = email.substring(0, at);
        String domain = email.substring(at + 1).toLowerCase();

        if (username.length() <= 2) {
            return username + "@" + domain;
        }

        String result = username.substring(0, 2);

        for (int i = 2; i < username.length(); i++) {
            result = result + "*";
        }

        return result + "@" + domain;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String email = input.nextLine();

        System.out.println(maskEmail(email));
    }
}
