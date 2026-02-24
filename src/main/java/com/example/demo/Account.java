package com.example.demo;

/*
 * Name: Joe Kwaku Ghartey Appiah
 * Student ID: N01728254
 */

import org.springframework.data.annotation.Id;

public abstract class Account {
    
    @Id
    private String id;
    public String accountHolder;
    private double balance;

    public Account() {}

    public Account(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getAccountHolder() { return accountHolder; }
    public void setAccountHolder(String accountHolder) { this.accountHolder = accountHolder; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public void deposit(double amount) {
        double newBalance = this.balance + amount;
        updateBalance(newBalance);
    }

    public void withdrawal(double amount) {
        if (this.balance >= amount) {
            double newBalance = this.balance - amount;
            updateBalance(newBalance);
        }
    }

    private void updateBalance(double newBalance) {
        this.balance = newBalance;
    }
}
