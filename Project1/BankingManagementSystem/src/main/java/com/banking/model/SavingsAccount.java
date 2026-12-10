package com.banking.model;

import java.time.LocalDate;

public class SavingsAccount extends Account {
    public SavingsAccount() { 
    	super(); 
    	}
    
    
    public SavingsAccount(long accountNumber, int customerId, double balance, LocalDate createdDate) {
    	
        super(accountNumber, customerId, "Savings", balance, createdDate);
    }
    
}