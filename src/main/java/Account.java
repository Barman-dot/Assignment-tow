/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CLICK
 */
public class Account {
    String accountNumber;
    double balance;

    public Account(String accountNumber, double balance) {
        if (accountNumber == null || accountNumber.isEmpty()) {
            System.out.println("Error: Account number cannot be null or empty.");
            return;
        }
        if (balance < 0) {
            System.out.println("Error: Balance cannot be negative.");
            return;
        }
        this.accountNumber = accountNumber;
        this.balance = balance;
        System.out.println("Account Number: " + this.accountNumber);
        System.out.println("Balance: " + this.balance);
    }

    public static void main(String[] args) {
        Account account1 = new Account("12345", 1000);
        Account account2 = new Account("", 500);
        Account account3 = new Account("67890", -200);
    }
}

