package test.java;

import org.junit.jupiter.api.Test;

import triunityhr.model.Permiso;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PermisoTest {

    @Test
    public void testGetNombre() {
        // Arrange
        String nombre = "Permiso 1";
        String identificador = "P001";
        Permiso permiso = new Permiso(nombre, identificador);

        // Act
        String result = permiso.getNombre();

        // Assert
        assertEquals(nombre, result);
    }

    @Test
    public void testSetNombre() {
        // Arrange
        String nombre = "Permiso 1";
        String identificador = "P001";
        Permiso permiso = new Permiso(nombre, identificador);

        // Act
        String newNombre = "Permiso Actualizado";
        permiso.setNombre(newNombre);

        // Assert
        assertEquals(newNombre, permiso.getNombre());
    }

    @Test
    public void testGetIdentificador() {
        // Arrange
        String nombre = "Permiso 1";
        String identificador = "P001";
        Permiso permiso = new Permiso(nombre, identificador);

        // Act
        String result = permiso.getIdentificador();

        // Assert
        assertEquals(identificador, result);
    }

    @Test
    public void testSetIdentificador() {
        // Arrange
        String nombre = "Permiso 1";
        String identificador = "P001";
        Permiso permiso = new Permiso(nombre, identificador);

        // Act
        String newIdentificador = "P002";
        permiso.setIdentificador(newIdentificador);

        // Assert
        assertEquals(newIdentificador, permiso.getIdentificador());
    }
}