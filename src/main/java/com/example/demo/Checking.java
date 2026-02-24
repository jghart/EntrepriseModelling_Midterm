package com.example.demo;

/*
 * Name: Joe Kwaku Ghartey Appiah
 * Student ID: N01728254
 */

import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "checking_accounts")
public class Checking extends Account {
    
    public double insufficientFundFee;

    public Checking() {}

    public Checking(String accountHolder, double balance, double insufficientFundFee) {
        super(accountHolder, balance);
        this.insufficientFundFee = insufficientFundFee;
    }

    public double getInsufficientFundFee() { return insufficientFundFee; }
    public void setInsufficientFundFee(double insufficientFundFee) { this.insufficientFundFee = insufficientFundFee; }

    // Placeholder object for Check
    public void processingCheck(Object check) {
        // Implementation for processing a check
    }
}