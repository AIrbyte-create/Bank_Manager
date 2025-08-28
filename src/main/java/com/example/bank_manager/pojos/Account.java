package com.example.bank_manager.pojos;

public class Account {
    protected String type;
    protected String owner;
    protected String number;
    protected double balance;

    public Account() {

    }

    public Account(String type, String owner, String number, double balance) {
        this.type = type;
        this.owner = owner;
        this.number = number;
        this.balance = balance;
    }

    public String getType() {
        return type;
    }

    public String getOwner() {
        return owner;
    }

    public String getNumber() {
        return number;
    }

    public double getBalance() {
        return balance;
    }


    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (balance - amount < 0) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public String toFileString() {
        return String.format("%s;%s;%s;%.2f", type, owner, number, balance);
    }

    @Override
    public String toString() {
        return String.format("%s Konto | Inhaber: %s | Nummer: %s | Guthaben: %.2f €", type, owner, number, balance);
    }
}
