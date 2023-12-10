package test.java;

import org.junit.jupiter.api.Test;
import triunityhr.model.Solicitud;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class SolicitudTest {

    @Test
    public void testMarcarEstadoAprobado() {
        // Arrange
        int id = 1;
        String tipo = "Vacaciones";
        Date fecha = new Date();
        String estado = "pendiente";
        String motivo = "N/A";
        Solicitud solicitud = new Solicitud(id, tipo, fecha, estado, motivo);

        // Act
        solicitud.marcarEstado("aprobado", null);

        // Assert
        assertEquals("aprobado", solicitud.getEstado());
        assertNull(solicitud.getMotivo());
    }

    @Test
    public void testMarcarEstadoNegado() {
        // Arrange
        int id = 1;
        String tipo = "Permiso";
        Date fecha = new Date();
        String estado = "pendiente";
        String motivo = "Falta de personal";
        Solicitud solicitud = new Solicitud(id, tipo, fecha, estado, motivo);

        // Act
        solicitud.marcarEstado("negado", "Falta de personal");

        // Assert
        assertEquals("negado", solicitud.getEstado());
        assertEquals("Falta de personal", solicitud.getMotivo());
    }

    @Test
    public void testMarcarEstadoInvalido() {
        // Arrange
        int id = 1;
        String tipo = "Permiso";
        Date fecha = new Date();
        String estado = "pendiente";
        String motivo = "N/A";
        Solicitud solicitud = new Solicitud(id, tipo, fecha, estado, motivo);

        // Act
        solicitud.marcarEstado("invalido", "Motivo inválido");

        // Assert
        assertEquals("pendiente", solicitud.getEstado());
        assertEquals("N/A", solicitud.getMotivo());
    }
}