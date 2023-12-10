package test.java;

import org.junit.jupiter.api.Test;
import triunityhr.model.Gerente;
import triunityhr.model.Permiso;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class GerenteTest {

    @Test
    public void testGetPermisos() {
        // Arrange
        Set<Permiso> permisos = new HashSet<>();
        permisos.add(new Permiso("Permiso 1", null));
        permisos.add(new Permiso("Permiso 2", null));
        Gerente gerente = new Gerente("John Doe", 30, 'M', "USA", 123456, "123 Main St", "123-456-7890",
                "john.doe@example.com", "Single", "Bachelor's", "Software Engineer", "EMP001", new ArrayList<>(),
                "2022-01-01", new HashSet<>(), new ArrayList<>(), "IT Department", new ArrayList<>(), new ArrayList<>(),
                "Gerente", permisos);

        // Act
        Set<Permiso> result = gerente.getPermisos();

        // Assert
        assertEquals(permisos, result);
    }

    @Test
    public void testSetPermisos() {
        // Arrange
        Set<Permiso> permisos = new HashSet<>();
        permisos.add(new Permiso("Permiso 1", null));
        permisos.add(new Permiso("Permiso 2", null));
        Gerente gerente = new Gerente("John Doe", 30, 'M', "USA", 123456, "123 Main St", "123-456-7890",
                "john.doe@example.com", "Single", "Bachelor's", "Software Engineer", "EMP001", new ArrayList<>(),
                "2022-01-01", new HashSet<>(), new ArrayList<>(), "IT Department", new ArrayList<>(), new ArrayList<>(),
                "Gerente", new HashSet<>());

        // Act
        gerente.setPermisos(permisos);

        // Assert
        assertEquals(permisos, gerente.getPermisos());
    }

}