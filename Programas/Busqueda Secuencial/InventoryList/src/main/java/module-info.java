module com.amilcarsystems.inventorylist {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.inventorylist to javafx.fxml;
    exports com.amilcarsystems.inventorylist;
    exports com.amilcarsystems.inventorylist.controller;
    opens com.amilcarsystems.inventorylist.controller to javafx.fxml;
}