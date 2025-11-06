module com.example.prjjavafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.prjjavafx to javafx.fxml;
    exports com.example.prjjavafx;
}