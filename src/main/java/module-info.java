module com.example.soleclipsadoproyecto {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.soleclipsadoproyecto to javafx.fxml;
    exports com.example.soleclipsadoproyecto;
}