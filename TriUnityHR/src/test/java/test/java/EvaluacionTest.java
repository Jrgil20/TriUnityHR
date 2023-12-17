package test.java;

import org.junit.jupiter.api.Test;
import triunityhr.model.Evaluacion;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class EvaluacionTest {

    @Test
    public void testGetResultado() {
        // Arrange
        String resultado = "Aprobado";
        String comentarios = "Buen desempeño";
        int calificacion = 90;
        String[] criterios = {"Criterio 1", "Criterio 2"};
        String areaEvaluada = "Área 1";
        int id = 1;
        String nombre = "Evaluación 1";
        LocalDateTime fecha = LocalDateTime.now();
        String descripccion = "Descripción de la evaluación";
        boolean estado = true;
        Evaluacion evaluacion = new Evaluacion(resultado, comentarios, calificacion, criterios, areaEvaluada, id, nombre, fecha, descripccion, estado);

        // Act
        String actualResultado = evaluacion.getResultado();

        // Assert
        assertEquals(resultado, actualResultado);
    }

    @Test
    public void testSetResultado() {
        // Arrange
        String resultado = "Aprobado";
        String comentarios = "Buen desempeño";
        int calificacion = 90;
        String[] criterios = {"Criterio 1", "Criterio 2"};
        String areaEvaluada = "Área 1";
        int id = 1;
        String nombre = "Evaluación 1";
        LocalDateTime fecha = LocalDateTime.now();
        String descripccion = "Descripción de la evaluación";
        boolean estado = true;
        Evaluacion evaluacion = new Evaluacion(resultado, comentarios, calificacion, criterios, areaEvaluada, id, nombre, fecha, descripccion, estado);

        // Act
        String newResultado = "Reprobado";
        evaluacion.setResultado(newResultado);
        String actualResultado = evaluacion.getResultado();

        // Assert
        assertEquals(newResultado, actualResultado);
    }

    // Add more test methods for other getters and setters

    @Test
    public void testConstructor() {
        // Arrange
        String resultado = "Aprobado";
        String comentarios = "Buen desempeño";
        int calificacion = 90;
        String[] criterios = {"Criterio 1", "Criterio 2"};
        String areaEvaluada = "Área 1";
        int id = 1;
        String nombre = "Evaluación 1";
        LocalDateTime fecha = LocalDateTime.now();
        String descripccion = "Descripción de la evaluación";
        boolean estado = true;

        // Act
        Evaluacion evaluacion = new Evaluacion(resultado, comentarios, calificacion, criterios, areaEvaluada, id, nombre, fecha, descripccion, estado);

        // Assert
        assertNotNull(evaluacion);
        assertEquals(resultado, evaluacion.getResultado());
        assertEquals(comentarios, evaluacion.getComentarios());
        assertEquals(calificacion, evaluacion.getCalificacion());
        assertArrayEquals(criterios, evaluacion.getCriterios());
        assertEquals(areaEvaluada, evaluacion.getAreaEvaluada());
        assertEquals(id, evaluacion.getId());
        assertEquals(nombre, evaluacion.getNombre());
        assertEquals(fecha, evaluacion.getFecha());
        assertEquals(descripccion, evaluacion.getDescripccion());
        assertEquals(estado, evaluacion.isEstado());
    }

    // Add more test methods for other methods in the Evaluacion class

}