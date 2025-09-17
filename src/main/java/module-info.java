module com.example.sportclub {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires java.sql;


    opens com.example.sportclub to javafx.fxml;
    exports com.example.sportclub;
}