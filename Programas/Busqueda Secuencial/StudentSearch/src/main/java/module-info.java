module com.amilcarsystems.studentsearch {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.studentsearch to javafx.fxml;
    exports com.amilcarsystems.studentsearch;
    exports com.amilcarsystems.studentsearch.controller;
    opens com.amilcarsystems.studentsearch.controller to javafx.fxml;
}