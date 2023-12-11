package test.java;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import triunityhr.model.Departamento;
import triunityhr.model.Encuesta;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;

public class EncuestaTest {

    private Encuesta encuesta;
    private Departamento departamento;

    @BeforeEach
    public void setUp() {
        // Arrange
        int id = 1;
        String nombre = "Encuesta de Satisfacción";
        LocalDateTime fecha = LocalDateTime.now();
        String descripcion = "Encuesta para medir la satisfacción de los empleados";
        boolean estado = true;
        ArrayList<String> preguntas = new ArrayList<>();
        ArrayList<String> respuestas = new ArrayList<>();
        departamento = new Departamento("Departamento de Pruebas", null, "D001", new String[]{"contacto1@example.com", "contacto2@example.com"}, new HashSet<>(), null);
        encuesta = new Encuesta(id, nombre, fecha, descripcion, estado, preguntas, respuestas, departamento);
    }

    @Test
    public void testAgregarPregunta() {
        // Act
        encuesta.agregarPregunta("¿Estás satisfecho con tu trabajo?");

        // Assert
        assertTrue(encuesta.getPreguntas().contains("¿Estás satisfecho con tu trabajo?"));
    }

    @Test
    public void testEliminarPregunta() {
        // Arrange
        encuesta.agregarPregunta("¿Estás satisfecho con tu trabajo?");

        // Act
        encuesta.eliminarPregunta("¿Estás satisfecho con tu trabajo?");

        // Assert
        assertFalse(encuesta.getPreguntas().contains("¿Estás satisfecho con tu trabajo?"));
    }

    @Test
    public void testModificarPregunta() {
        // Arrange
        encuesta.agregarPregunta("¿Estás satisfecho con tu trabajo?");

        // Act
        encuesta.modificarPregunta("¿Estás satisfecho con tu trabajo?", "¿Cómo te sientes en tu trabajo?");

        // Assert
        assertTrue(encuesta.getPreguntas().contains("¿Cómo te sientes en tu trabajo?"));
        assertFalse(encuesta.getPreguntas().contains("¿Estás satisfecho con tu trabajo?"));
    }

   
}