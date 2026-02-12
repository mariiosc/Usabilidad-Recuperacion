module com.miapp.recuperacionusabilidad {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.miapp.recuperacionusabilidad to javafx.fxml;
    exports com.miapp.recuperacionusabilidad;
}
