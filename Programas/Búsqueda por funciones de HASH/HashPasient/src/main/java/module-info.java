module com.amilcarsystems.hashpasient {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.hashpasient to javafx.fxml;
    exports com.amilcarsystems.hashpasient;
    exports com.amilcarsystems.hashpasient.controller;
    opens com.amilcarsystems.hashpasient.controller to javafx.fxml;
}