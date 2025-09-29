package BankAccountSimulation;

//Bank Account Simulation
//Task 5 - Java OOP

import java.util.ArrayList;
import java.util.Scanner;

//Class to represent a Bank Account
class BankAccount {
 private String accountHolder;
 private double balance;
 private ArrayList<String> transactionHistory;

 // Constructor (used when creating a new account)
 public BankAccount(String accountHolder, double initialBalance) {
     this.accountHolder = accountHolder;
     this.balance = initialBalance;
     this.transactionHistory = new ArrayList<>();
     transactionHistory.add("Account created with balance: " + initialBalance);
 }

 // Deposit money
 public void deposit(double amount) {
     if (amount > 0) {
         balance += amount;
         transactionHistory.add("Deposited: " + amount);
         System.out.println("Successfully deposited ₹" + amount);
     } else {
         System.out.println("Invalid deposit amount!");
     }
 }

 // Withdraw money
 public void withdraw(double amount) {
     if (amount > 0 && amount <= balance) {
         balance -= amount;
         transactionHistory.add("Withdrawn: " + amount);
         System.out.println("Successfully withdrawn ₹" + amount);
     } else {
         System.out.println("Insufficient balance or invalid amount!");
     }
 }

 // Check current balance
 public void checkBalance() {
     System.out.println("Current Balance: ₹" + balance);
 }

 // Print transaction history
 public void printTransactions() {
     System.out.println("Transaction History for " + accountHolder + ":");
     for (String transaction : transactionHistory) {
         System.out.println(transaction);
     }
 }
}

//Main class to run the program
public class BankAccountSimulation {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     // Create an account
     System.out.print("Enter account holder name: ");
     String name = sc.nextLine();
     System.out.print("Enter initial balance: ");
     double initialBalance = sc.nextDouble();

     BankAccount account = new BankAccount(name, initialBalance);

     // Menu-driven program
     while (true) {
         System.out.println("Bank Menu");
         System.out.println("1. Deposit");
         System.out.println("2. Withdraw");
         System.out.println("3. Check Balance");
         System.out.println("4. Transaction History");
         System.out.println("5. Exit");
         System.out.print("Choose an option: ");
         int choice = sc.nextInt();

         switch (choice) {
             case 1:
                 System.out.print("Enter deposit amount: ");
                 double depositAmount = sc.nextDouble();
                 account.deposit(depositAmount);
                 break;
             case 2:
                 System.out.print("Enter withdraw amount: ");
                 double withdrawAmount = sc.nextDouble();
                 account.withdraw(withdrawAmount);
                 break;
             case 3:
                 account.checkBalance();
                 break;
             case 4:
                 account.printTransactions();
                 break;
             case 5:
                 System.out.println("Thank you for banking with us!");
                 sc.close();
                 return; // Exit program
             default:
                 System.out.println("Invalid option! Please try again.");
         }
     }
 }
}