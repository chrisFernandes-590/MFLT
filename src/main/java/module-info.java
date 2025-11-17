module com.example.mflt {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.mflt to javafx.fxml;
    exports com.example.mflt;
}