module org.example.aj {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.aj to javafx.fxml;
    exports org.example.aj;
}