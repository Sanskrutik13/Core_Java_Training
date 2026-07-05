package com.mmcoe.pojo;

public class Accounts {

    private double balance;

    public Accounts(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public double deposite(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount should be positive");
        }

        balance += amount;
        return balance;
    }

    public double withdraw(double amount) throws BalanceException {

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount should be positive");
        }

        if (amount > balance) {
            throw new BalanceException("Insufficient balance");
        }

        balance -= amount;
        return balance;
    }
}