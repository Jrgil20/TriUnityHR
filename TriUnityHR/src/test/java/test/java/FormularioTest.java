package test.java;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import triunityhr.model.Formulario;

import java.time.LocalDateTime;

public class FormularioTest {

    @Test
    public void testGettersAndSetters() {
        // Arrange
        int id = 1;
        String nombre = "Formulario de prueba";
        LocalDateTime fecha = LocalDateTime.now();
        String descripcion = "Descripción del formulario";
        boolean estado = true;

        // Act
        Formulario formulario = new Formulario(id, nombre, fecha, descripcion, estado);

        // Assert
        Assertions.assertEquals(id, formulario.getId());
        Assertions.assertEquals(nombre, formulario.getNombre());
        Assertions.assertEquals(fecha, formulario.getFecha());
        Assertions.assertEquals(descripcion, formulario.getDescripccion());
        Assertions.assertEquals(estado, formulario.isEstado());
    }
}