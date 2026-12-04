module com.argandona.tiendaropa {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires java.sql;

    opens com.argandona.tiendaropa to javafx.fxml;
    exports com.argandona.tiendaropa;
    exports com.argandona.tiendaropa.controller;
    opens com.argandona.tiendaropa.controller to javafx.fxml;

    opens com.argandona.tiendaropa.model to javafx.base;
}