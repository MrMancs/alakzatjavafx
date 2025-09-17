module com.example.alakzatjavafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.alakzatjavafx to javafx.fxml;
    exports com.example.alakzatjavafx;
}