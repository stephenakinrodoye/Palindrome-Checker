module com.example.palindromechecker {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.palindromechecker to javafx.fxml;
    exports com.example.palindromechecker;
}