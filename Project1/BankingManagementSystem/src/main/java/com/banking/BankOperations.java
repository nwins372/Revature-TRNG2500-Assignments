package com.banking;

import java.sql.SQLException;
import java.util.List;

import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.model.Transaction;

public interface BankOperations {

    int createCustomer(String name, String email, String phone) throws SQLException;

    long createAccount(int customerId, String accountType) throws SQLException, InvalidAccountException;

    void viewCustomerDetails(int customerId) throws SQLException, InvalidAccountException;

    double checkBalance(long accountNumber) throws SQLException, InvalidAccountException;

    void deposit(long accountNumber, double amount) throws SQLException, InvalidAccountException;

    void withdraw(long accountNumber, double amount)
            throws SQLException, InvalidAccountException, InsufficientBalanceException;

    void transfer(long fromAccount, long toAccount, double amount)
            throws SQLException, InvalidAccountException, InsufficientBalanceException;

    List<Transaction> viewTransactionHistory(long accountNumber) throws SQLException, InvalidAccountException;
}