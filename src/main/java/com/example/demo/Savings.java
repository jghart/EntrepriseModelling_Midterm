package com.example.demo;

/*
 * Name: Joe Kwaku Ghartey Appiah
 * Student ID: N01728254
 */

import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "savings_accounts")
public class Savings extends Account {
    
    private double interestRate;

    public Savings() {}

    public Savings(String accountHolder, double balance, double interestRate) {
        super(accountHolder, balance);
        this.interestRate = interestRate;
    }

    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }

    private void depositMonthlyInterest() {
        double interest = getBalance() * (interestRate / 100);
        deposit(interest);
    }
}