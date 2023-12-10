module TriUnityHR {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;
    requires java.logging;
    requires java.base;
    requires java.xml;
    requires java.xml.crypto;
    requires com.google.gson;
    requires mongodb.driver;
    requires org.mongodb.bson;    
    //requires org.mongodb.driver.core;

    opens triunityhr.controller to javafx.fxml;

    exports triunityhr.controller;
    exports triunityhr; // Exporta el nuevo paquete
}