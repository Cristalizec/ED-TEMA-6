module com.amilcarsystems.hashsecurity {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.hashsecurity to javafx.fxml;
    exports com.amilcarsystems.hashsecurity;
    exports com.amilcarsystems.hashsecurity.controller;
    opens com.amilcarsystems.hashsecurity.controller to javafx.fxml;
}