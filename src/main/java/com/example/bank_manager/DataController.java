package com.example.bank_manager;

import com.example.bank_manager.io.FileAccess;
import com.example.bank_manager.pojos.*;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.List;

public class DataController {

    public List<Account> load() {
        List<Account> list = new ArrayList<>();
        for (String line : FileAccess.readAllLines()) {
            Account a = parse(line);
            if (a != null){
                list.add(a);
            }
        }
        return list;
    }

    public void save(ObservableList<Account> items) {
        FileAccess.writeAll(items);
    }

    private Account parse(String line) {
        String[] t = line.split(";");

        if (t.length < 4) {
            return null;
        }
        String type = t[0];
        String owner = t[1];
        String number = t[2];
        double balance;
        try {
            balance = Double.parseDouble(t[3]);
        } catch (Exception e) {
            return null;
        }

        if (type.equals("CHECKING")) {
            double overdraft = 0.0;
            if (t.length >= 5) {
                try {
                    overdraft = Double.parseDouble(t[4]);
                } catch (Exception e) {
                    overdraft = 0.0;
                }
            }
            return new CheckingAccount(owner, number, balance, overdraft);
        } else {
            if (type.equals("SAVINGS")) {
                double interest = 0.0;
                if (t.length >= 5) {
                    try {
                        interest = Double.parseDouble(t[4]);
                    } catch (Exception e) {
                        interest = 0.0;
                    }
                }
                return new SavingsAccount(owner, number, balance, interest);
            } else {
                return new Account(type, owner, number, balance);
            }
        }

    }

    private double parseDoubleSafe(String s) {
        try {
            return Double.parseDouble(s);
        } catch (Exception e) {
            return 0.0;
        }
    }
}
