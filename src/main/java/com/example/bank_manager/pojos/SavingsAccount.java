package com.example.bank_manager.pojos;

public class SavingsAccount extends Account {
    private double interest;

    public SavingsAccount(String owner, String number, double balance, double interest) {
        super("SAVINGS", owner, number, balance);
        this.interest = interest;
    }

    public double getInterest() {
        return interest;
    }

    public void applyInterest() {
        balance += balance * (interest / 100.0);
    }

    @Override
    public String toFileString() {
        return String.format("%s;%s;%s;%.2f;%.2f", type, owner, number, balance, interest);
    }

    @Override
    public String toString() {
        return String.format("%s Konto | Inhaber: %s | Nummer: %s | Guthaben: %.2f €", type, owner, number, balance);
    }
}
