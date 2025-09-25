module com.example.gridpanejavafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.gridpanejavafx to javafx.fxml;
    exports com.example.gridpanejavafx;
}