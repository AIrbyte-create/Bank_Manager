package com.example.bank_manager;

import com.example.bank_manager.pojos.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class Controller {

    @FXML
    private ComboBox<String> typeCombo;
    @FXML
    private TextField ownerField;
    @FXML
    private TextField numberField;
    @FXML
    private TextField balanceField;
    @FXML
    private TextField overdraftField;
    @FXML
    private TextField interestField;
    @FXML
    private Button createBtn;
    @FXML
    private Button depositBtn;
    @FXML
    private Button withdrawBtn;
    @FXML
    private Button deleteBtn;
    @FXML
    private Button applyInterestBtn;
    @FXML
    private ListView<Account> listView;

    private final ObservableList<Account> items = FXCollections.observableArrayList();
    private final DataController data = new DataController();

    @FXML
    public void initialize() {
        typeCombo.getItems().addAll("CHECKING", "SAVINGS");
        typeCombo.getSelectionModel().selectFirst();
        typeCombo.setOnAction(e -> toggleExtras());
        toggleExtras();

        listView.setItems(items);
        createBtn.setOnAction(e -> handleCreate());
        depositBtn.setOnAction(e -> handleDeposit());
        withdrawBtn.setOnAction(e -> handleWithdraw());
        deleteBtn.setOnAction(e -> handleDelete());
        applyInterestBtn.setOnAction(e -> handleApplyInterest());

        items.addAll(data.load());
    }

    private void toggleExtras() {
        boolean isChecking = "CHECKING".equals(typeCombo.getValue());
        overdraftField.setDisable(!isChecking);
        interestField.setDisable(isChecking);
    }

    private void handleCreate() {
        String type = typeCombo.getValue();
        String owner = ownerField.getText().trim();
        String number = numberField.getText().trim();
        String balTxt = balanceField.getText().trim();
        if (owner.isEmpty() || number.isEmpty() || balTxt.isEmpty()) {
            alert("Fehler", "Felder ausfüllen");
            return;
        }
        double bal;
        try {
            bal = Double.parseDouble(balTxt);
        } catch (Exception ex) {
            alert("Fehler", "Balance Zahl");
            return;
        }

        Account a = null;
        if ("CHECKING".equals(type)) {
            double od = parseDoubleSafe(overdraftField.getText().trim());
            a = new CheckingAccount(owner, number, bal, od);
        } else if ("SAVINGS".equals(type)) {
            double ir = parseDoubleSafe(interestField.getText().trim());
            a = new SavingsAccount(owner, number, bal, ir);
        }
        if (a != null) {
            items.add(a);
            data.save(items);
            clearInputs();
        }
    }

    private void handleDeposit() {
        Account a = listView.getSelectionModel().getSelectedItem();
        if (a == null) {
            alert("Funktioniert ned", "Kein Konto gewählt");
            return;
        }
        TextInputDialog d = new TextInputDialog("100");
        d.setHeaderText(null);
        d.setTitle("Einzahlen");
        d.setContentText("Betrag:");
        d.showAndWait().ifPresent(s -> {
            double v = parseDoubleSafe(s);
            if (v <= 0) {
                alert("Fehler", "Ungültiger Betrag");
                return;
            }
            a.deposit(v);
            listView.refresh();
            data.save(items);
        });
    }

    private void handleWithdraw() {
        Account a = listView.getSelectionModel().getSelectedItem();
        if (a == null) {
            alert("Funktioniert ned", "Kein Konto gewählt");
            return;
        }
        TextInputDialog d = new TextInputDialog("50");
        d.setHeaderText(null);
        d.setTitle("Abheben");
        d.setContentText("Betrag:");
        d.showAndWait().ifPresent(s -> {
            double v = parseDoubleSafe(s);
            if (v <= 0) {
                alert("Fehler", "Ungültiger Betrag");
                return;
            }
            boolean ok = a.withdraw(v);
            if (!ok) {
                alert("Fehler", "Nicht genug Guthaben/Limit");
                return;
            }
            listView.refresh();
            data.save(items);
        });
    }

    private void handleDelete() {
        int i = listView.getSelectionModel().getSelectedIndex();
        if (i < 0) {
            alert("FFehler", "Kein Konto gewählt");
            return;
        }
        items.remove(i);
        data.save(items);
    }

    private void handleApplyInterest() {
        Account a = listView.getSelectionModel().getSelectedItem();
        if (!(a instanceof SavingsAccount)) {
            alert("Fehler", "Nur Sparbuch");
            return;
        }
        ((SavingsAccount) a).applyInterest();
        listView.refresh();
        data.save(items);
    }

    private void clearInputs() {
        ownerField.clear();
        numberField.clear();
        balanceField.clear();
        overdraftField.clear();
        interestField.clear();
    }

    private void alert(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    private double parseDoubleSafe(String s) {
        try {
            return Double.parseDouble(s);
        } catch (Exception e) {
            return 0.0;
        }
    }

    public void onClose() {
        data.save(items);
    }
}
