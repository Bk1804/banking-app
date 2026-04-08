package com.turkcell;

import java.util.Scanner;

public class banking {
    // DECLARE VARIABLES
    static Scanner scanner = new Scanner(System.in); // CLASS SCOPE SCANNER (accessible throughout the whole program)

    public static void main(String[] args) {
        boolean isRunning = true;
        double balance = 1000.00;
    // DISPLAY MENU
        while (isRunning) {
            System.out.println("\nWELCOME TO THE BANKING PROGRAM!");
            System.out.printf("Your current balance is: %.2f USD\n", balance);
            System.out.println("***************");
            System.out.println("\n1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("***************");
            System.out.print("Enter your choice (1-4): ");
            int choice = scanner.nextInt();
        // GET AND PROCESS USER'S CHOICE
            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> {
                    balance += deposit();
                }
                case 3 -> {
                    balance -= withdraw(balance);
                }
                case 4 -> isRunning = false;
                default -> System.out.println("INVALID CHOICE");
            }

        }
        scanner.close();
        System.out.println("You have exited the program. Have a nice day!");
    }

    // SHOW BALANCE
    static void showBalance(double x){
        System.out.printf("Your current balance is: %.2f USD\n",x);
    }
    // DEPOSIT
    static double deposit(){
        double amount;
        System.out.print("Enter the amount you wish to deposit: ");
        amount = scanner.nextDouble();
        if (amount < 0) {
            System.out.println("Deposit amount can not be negative!");
            return 0;
        } else {
            return amount;
        }
    }

    // WITHDRAW
    static double withdraw(double balance){
        double amount;
        System.out.print("Enter the amount you wish to withdraw: ");
        amount = scanner.nextDouble();
        if (balance < amount) {
            System.out.println("INSUFFICIENT FUNDS");
            return 0;
        } else if (amount < 0) {
            System.out.println("Amount can not be negative!");
            return 0;
        } else {
            return amount;
        }
    }

}
