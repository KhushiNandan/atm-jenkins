package com.example.maven_atm;






public class ATM {

    private String accountNumber;
    private int pin;
    private double balance;

    public ATM(String accountNumber, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    // Login validation
    public boolean login(String accountNumber, int pin) {
        return this.accountNumber.equals(accountNumber)
                && this.pin == pin;
    }

    // Check account balance
    public double checkBalance() {
        return balance;
    }

    // Withdraw money
    public String withdraw(double amount) {

        if (amount <= 0) {
            return "Invalid amount";
        }

        if (amount > balance) {
            return "Insufficient balance";
        }

        balance -= amount;

        return "Amount withdrawn successfully";
    }

    // Deposit money
    public String deposit(double amount) {

        if (amount <= 0) {
            return "Invalid amount";
        }

        balance += amount;

        return "Balance updated successfully";
    }

    // Change ATM PIN
    public boolean changePin(int oldPin, int newPin) {

        if (this.pin != oldPin) {
            return false;
        }

        if (newPin < 1000 || newPin > 9999) {
            return false;
        }

        if (oldPin == newPin) {
            return false;
        }

        this.pin = newPin;

        return true;
    }
}
//the end of code
