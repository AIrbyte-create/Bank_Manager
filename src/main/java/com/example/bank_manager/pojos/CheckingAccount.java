package com.example.bank_manager.pojos;

public class CheckingAccount extends Account {
    private double overdraft;

    public CheckingAccount(String owner, String number, double balance, double overdraft) {
        super("CHECKING", owner, number, balance);
        this.overdraft = overdraft;
    }

    public double getOverdraft() {
        return overdraft;
    }

    @Override
    public boolean withdraw(double amount) {
        if (balance - amount < -overdraft)
        {
            return false;
        }
        balance -= amount;
        return true;
    }

    @Override
    public String toFileString() {
        return String.format("%s;%s;%s;%.2f;%.2f", type, owner, number, balance, overdraft);
    }

    @Override
    public String toString() {
        return String.format("%s Konto | Inhaber: %s | Nummer: %s | Guthaben: %.2f €", type, owner, number, balance);
    }
}
