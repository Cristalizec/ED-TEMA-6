module com.amilcarsystems.busquedasecuencial {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.busquedasecuencial to javafx.fxml;
    exports com.amilcarsystems.busquedasecuencial;
    exports com.amilcarsystems.busquedasecuencial.controller;
    opens com.amilcarsystems.busquedasecuencial.controller to javafx.fxml;
}