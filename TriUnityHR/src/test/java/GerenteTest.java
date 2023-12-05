import org.junit.jupiter.api.Test;
import triunityhr.model.Gerente;
import triunityhr.model.Permiso;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class GerenteTest {

    @Test
    public void testAgregarPermiso() {
        // Arrange
        Gerente gerente = new Gerente(/* provide constructor arguments */);
        Permiso permiso = new Permiso(/* provide permiso details */);

        // Act
        gerente.agregarPermiso(permiso);

        // Assert
        Set<Permiso> permisos = gerente.getPermisos();
        assertTrue(permisos.contains(permiso));
    }

    @Test
    public void testEliminarPermiso() {
        // Arrange
        Gerente gerente = new Gerente(/* provide constructor arguments */);
        Permiso permiso = new Permiso(/* provide permiso details */);
        gerente.agregarPermiso(permiso);

        // Act
        gerente.eliminarPermiso(permiso);

        // Assert
        Set<Permiso> permisos = gerente.getPermisos();
        assertFalse(permisos.contains(permiso));
    }

    @Test
    public void testPlanificarEvento() {
        // Arrange
        Gerente gerente = new Gerente(/* provide constructor arguments */);
        // provide necessary variables for planificarEvento method

        // Act
        Evento evento = gerente.planificarEvento(/* provide necessary arguments */);

        // Assert
        assertNotNull(evento);
        // Add more assertions to validate the properties of the created evento
    }

    @Test
    public void testCrearEncuesta() {
        // Arrange
        Gerente gerente = new Gerente(/* provide constructor arguments */);
        // provide necessary variables for Encuesta constructor

        // Act
        Encuesta encuesta = gerente.crearEncuesta(/* provide necessary arguments */);

        // Assert
        assertNotNull(encuesta);
        // Add more assertions to validate the properties of the created encuesta
    }
}