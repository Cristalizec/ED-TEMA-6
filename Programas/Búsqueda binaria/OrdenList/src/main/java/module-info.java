module com.amilcarsystems.ordenlist {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.ordenlist to javafx.fxml;
    exports com.amilcarsystems.ordenlist;
    exports com.amilcarsystems.ordenlist.controller;
    opens com.amilcarsystems.ordenlist.controller to javafx.fxml;
}