/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sheetpractical7;

/**
 *
 * @author Malak Osama
 */


import java.util.Scanner;

class BankAccount {
    
    private String accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount() {
        accountNumber = "N/A";
        accountHolder = "Unknown";
        balance = 0.0;
    }

    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        } else if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: " + amount);
        } else {
            System.out.println("Insufficient balance. Withdrawal denied.");
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }
}

public class q1 {
    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {
            System.out.print("Enter account number: ");
            String number = in.nextLine();
            
            System.out.print("Enter account holder name: ");
            String holder = in.nextLine();
            
            System.out.print("Enter initial balance: ");
            double initialBalance = in.nextDouble();
            
            BankAccount account = new BankAccount(number, holder, initialBalance);
            
            System.out.print("Enter amount to deposit: ");
            double depositAmount = in.nextDouble();
            account.deposit(depositAmount);
            
            System.out.print("Enter amount to withdraw: ");
            double withdrawAmount = in.nextDouble();
            account.withdraw(withdrawAmount);
            
            System.out.println("\n--- Account Information ---");
            System.out.println("Account Number: " + account.getAccountNumber());
            System.out.println("Account Holder: " + account.getAccountHolder());
            System.out.println("Balance: " + account.getBalance());

            BankAccount defaultAccount = new BankAccount();
            System.out.println("\n--- Default Account ---");
            System.out.println("Account Number: " + defaultAccount.getAccountNumber());
            System.out.println("Account Holder: " + defaultAccount.getAccountHolder());
            System.out.println("Balance: " + defaultAccount.getBalance());
        }
    }
}