module com.amilcarsystems.binarygames {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.binarygames to javafx.fxml;
    exports com.amilcarsystems.binarygames;
    exports com.amilcarsystems.binarygames.controller;
    opens com.amilcarsystems.binarygames.controller to javafx.fxml;
}