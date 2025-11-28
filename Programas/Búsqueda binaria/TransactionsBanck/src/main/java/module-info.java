module com.amilcarsystems.transactionsbanck {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.transactionsbanck to javafx.fxml;
    exports com.amilcarsystems.transactionsbanck;
    exports com.amilcarsystems.transactionsbanck.controller;
    opens com.amilcarsystems.transactionsbanck.controller to javafx.fxml;
}