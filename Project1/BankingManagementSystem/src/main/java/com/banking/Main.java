package com.banking;

import java.util.Scanner;

import com.banking.operations.BankingOperations;
import com.banking.utility.InputUtility;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankingOperations bo = new BankingOperations();
        boolean running = true;

        while (running) {
            System.out.println("====================================");
            System.out.println("\tBANKING MANAGEMENT SYSTEM");
            System.out.println("====================================");
            System.out.println("1. Create Customer");
            System.out.println("2. Create Bank Account");
            System.out.println("3. View Customer Details");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Check Account Balance");
            System.out.println("7. Transfer Money");
            System.out.println("8. View Transaction History");
            System.out.println("9. Exit");
            int menuChoice = InputUtility.readInt(sc, "Enter your choice (1-9): ");

            switch (menuChoice) {
            
            	// Creating a customer
                case 1:
                    String name  = InputUtility.readLine(sc, "Name: ");
                    String email = InputUtility.readLine(sc, "Email: ");
                    String phone = InputUtility.readLine(sc, "Phone: ");
                    try {
                        int id = bo.createCustomer(name, email, phone);
                        System.out.println("Customer created with ID: " + id);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
               
                // Creating a Savings or Current account
                case 2:
                    int customerId = InputUtility.readInt(sc, "Customer ID: ");
                    String type = InputUtility.readLine(sc, "Account type (Savings/Current): ");
                    try {
                        long accNum = bo.createAccount(customerId, type);
                        System.out.println("Account created. Account number: " + accNum);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
             
                // Viewing details of existing customer
                case 3:
                    int viewId = InputUtility.readInt(sc, "Customer ID: ");
                    try {
                        bo.viewCustomerDetails(viewId);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
              
                // Depositing money into an existing account
                case 4:
                    long depAcc = InputUtility.readLong(sc, "Account number: ");
                    double depAmt = InputUtility.readDouble(sc, "Amount: ");
                    try {
                        bo.deposit(depAcc, depAmt);
                        System.out.println("Deposit successful.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
               
                // Withdraw money from existing account
                case 5:
                    long wAcc = InputUtility.readLong(sc, "Account number: ");
                    double wAmt = Double.parseDouble(InputUtility.readLine(sc, "Amount: "));
                    try {
                        bo.withdraw(wAcc, wAmt);
                        System.out.println("Withdrawal successful.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
               
                 // Check balance of existing account
                case 6:
                    long balAcc = InputUtility.readLong(sc, "Account number: ");
                    try {
                        System.out.println("Balance: " + bo.checkBalance(balAcc));
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
               
                // Transferring money from one account to another
                case 7: 
                    long fromAcc = InputUtility.readLong(sc, "Sender account number: ");
                    long toAcc = InputUtility.readLong(sc, "Receiver account number: ");
                    try {
                        double tAmt = Double.parseDouble(InputUtility.readLine(sc, "Amount: "));
                        bo.transfer(fromAcc, toAcc, tAmt);
                        System.out.println("Transfer successful.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
               
                // View all transactions for an account
                case 8:
                    long histAcc = InputUtility.readLong(sc, "Account number: ");
                    try {
                        bo.viewTransactionHistory(histAcc);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
               
                case 9:
                    System.out.println("Exiting Banking Management System. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please pick a number from 1 to 9.");
                    break;
            }
            System.out.println();
        }

        sc.close();
    }


}