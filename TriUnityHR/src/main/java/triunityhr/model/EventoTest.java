package triunityhr.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EventoTest {

    @Test
    public void testToString() {
        // Arrange
        Evento evento = new Evento();
        evento.setNombre("Evento de prueba");
        evento.setHoraInicio("10:00 AM");
        evento.setHoraCierre("12:00 PM");
        evento.setEncargado("John Doe");
        evento.setFecha("2022-10-01");
        evento.setLugar("Conference Room");

        // Act
        String result = evento.toString();

        // Assert
        String expected = "Evento{" +
                "nombre='Evento de prueba'" +
                ", horaInicio=10:00 AM" +
                ", horaCierre=12:00 PM" +
                ", encargado=John Doe" +
                ", fecha=2022-10-01" +
                ", lugar='Conference Room'" +
                '}';
        assertEquals(expected, result);
    }
}