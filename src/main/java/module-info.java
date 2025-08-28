module com.example.bank_manager {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.bank_manager to javafx.fxml;
    exports com.example.bank_manager;
}