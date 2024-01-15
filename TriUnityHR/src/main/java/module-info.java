module TriUnityHR {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive java.sql;
    requires java.sql.rowset;
    requires java.desktop;
    requires java.logging;
    requires java.base;
    requires java.xml;
    requires java.xml.crypto;
    requires com.google.gson;
    requires mail;

    opens triunityhr.controller to javafx.fxml;
    opens triunityhr.model to javafx.base;

    exports triunityhr.model;
    exports triunityhr.controller;
    exports triunityhr; // Exporta el nuevo paquete
}