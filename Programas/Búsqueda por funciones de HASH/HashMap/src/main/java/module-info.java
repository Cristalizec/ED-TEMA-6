module com.amilcarsystems.hashmap {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.hashmap to javafx.fxml;
    exports com.amilcarsystems.hashmap;
    exports com.amilcarsystems.hashmap.controller;
    opens com.amilcarsystems.hashmap.controller to javafx.fxml;
}