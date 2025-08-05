module com.example.itproger {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.itproger to javafx.fxml;
    exports com.example.itproger;
}