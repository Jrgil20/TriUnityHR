
package triunityhr.test;

import org.junit.jupiter.api.Test;

import triunityhr.model.Informe;

//import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;

public class InformeTest {

    @Test
    public void testExportarInformeJson() {
        // Arrange
        int id = 1;
        Date fecha = new Date();
        String datos = "Datos del informe";
        String analisis = "Análisis del informe";
        Informe informe = new Informe(id, fecha, datos, analisis);

        // Act
        informe.exportarInforme("json");

        // Assert
        // Add your assertions here to verify the exported JSON file
    }

    @Test
    public void testExportarInformeTxt() {
        // Arrange
        int id = 1;
        Date fecha = new Date();
        String datos = "Datos del informe";
        String analisis = "Análisis del informe";
        Informe informe = new Informe(id, fecha, datos, analisis);

        // Act
        informe.exportarInforme("txt");

        // Assert
        // Add your assertions here to verify the exported TXT file
    }

    @Test
    public void testExportarInformeInvalidFormat() {
        // Arrange
        int id = 1;
        Date fecha = new Date();
        String datos = "Datos del informe";
        String analisis = "Análisis del informe";
        Informe informe = new Informe(id, fecha, datos, analisis);

        // Act
        informe.exportarInforme("invalid");

        // Assert
        // Add your assertions here to verify the console output
    }
}