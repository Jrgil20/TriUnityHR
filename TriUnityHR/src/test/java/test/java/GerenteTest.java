package test.java;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import triunityhr.model.Empleado;
import triunityhr.model.Gerente;
import triunityhr.model.Permiso;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class GerenteTest {

    private Gerente gerente;
    private Empleado empleado;

    @BeforeEach
    public void setUp() {
        gerente = new Gerente("John Doe", 30, 'M', "USA", 123456, "123 Main St", "123-456-7890",
                "john.doe@example.com", "Single", "Bachelor's", "Software Engineer", "MGR001", new ArrayList<>(),
                "2022-01-01", new ArrayList<>(), "IT Department", new ArrayList<>(), new ArrayList<>(),
                "Gerente");

        empleado = new Empleado();
        empleado.setNombre("Ana García");
        empleado.setIDdeEmpleado("EMP042");
        empleado.setDepartamento("IT Department");
        empleado.setPuesto("Desarrolladora");
    }

    @Test
    public void testGetPermisos() {
        // Arrange
        Set<Permiso> permisos = new HashSet<>();
        permisos.add(new Permiso("Permiso 1", null));
        permisos.add(new Permiso("Permiso 2", null));

        // Act
        gerente.setPermisos(permisos);
        Set<Permiso> result = gerente.getPermisos();

        // Assert
        assertEquals(permisos, result);
    }

    @Test
    public void testAgregarYEliminarPermiso() {
        // Arrange
        Permiso permiso = new Permiso("Acceso Base de Datos", null);

        // Act & Assert
        gerente.agregarPermiso(permiso);
        assertTrue(gerente.getPermisos().contains(permiso));

        gerente.eliminarPermiso(permiso);
        assertFalse(gerente.getPermisos().contains(permiso));
    }

    @Test
    public void testAsignarTareaSimple() {
        // Act
        gerente.asignarTarea(empleado, "Revisar arquitectura de microservicios");

        // Assert
        assertEquals(1, empleado.getTareas().size());
        assertEquals("Revisar arquitectura de microservicios", empleado.getTareas().get(0));

        assertEquals(1, gerente.getTareasAsignadas().size());
        assertTrue(gerente.getTareasAsignadas().get(0).contains("Ana García"));
        assertTrue(gerente.getTareasAsignadas().get(0).contains("Revisar arquitectura de microservicios"));
    }

    @Test
    public void testAsignarTareaConDescripcion() {
        // Act
        gerente.asignarTarea(empleado, "Auditoría de seguridad", "Revisar endpoints públicos");

        // Assert
        assertEquals(1, empleado.getTareas().size());
        assertEquals("Auditoría de seguridad - Revisar endpoints públicos", empleado.getTareas().get(0));

        assertEquals(1, gerente.getTareasAsignadas().size());
        assertTrue(gerente.getTareasAsignadas().get(0).contains("Revisar endpoints públicos"));
    }

    @Test
    public void testAsignarTareaEmpleadoNulo() {
        // Act & Assert
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            gerente.asignarTarea(null, "Tarea válida");
        });
        assertEquals("El empleado no puede ser nulo", ex.getMessage());
    }

    @Test
    public void testAsignarTareaNombreVacioONulo() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            gerente.asignarTarea(empleado, null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            gerente.asignarTarea(empleado, "   ");
        });
    }
}