package com.example.bank_manager.io;

import com.example.bank_manager.pojos.Account;
import javafx.collections.ObservableList;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class FileAccess {

    private static final Path STORAGE_PATH = Path.of(
            System.getProperty("user.dir"),
            "src",
            "main",
            "resources",
            "com",
            "example",
            "bank_manager",
            "data",
            "accounts.txt"
    );

    public static List<String> readAllLines() {
        try {
            if (!Files.exists(STORAGE_PATH)) {
                return new ArrayList<>();
            }
            return Files.readAllLines(STORAGE_PATH);
        } catch (IOException e) {
            System.out.println("Lesefehler: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static void writeAll(ObservableList<Account> items) {
        try {
            Files.createDirectories(STORAGE_PATH.getParent());
        } catch (IOException ignored) {
        }
        try (BufferedWriter w = Files.newBufferedWriter(STORAGE_PATH)) {
            for (Account a : items) {
                w.write(a.toFileString());
                w.newLine();
            }
        } catch (IOException e) {
            System.out.println("Schreibfehler: " + e.getMessage());
        }
    }
}
