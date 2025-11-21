module com.example.javafxinterface {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.javafxinterface to javafx.fxml;
    exports com.example.javafxinterface;
}