package triunityhr.test;

import org.junit.jupiter.api.Test;

import triunityhr.model.Empleado;
import triunityhr.model.Evento;

import static org.junit.jupiter.api.Assertions.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.ParseException;
import java.sql.Time;


public class EventoTest {

    @Test
    public void testToString() {
        // Arrange
        Evento evento = new Evento();
        evento.setNombre("Evento de prueba");       
        evento.setHoraInicio(Time.valueOf("10:00:00"));
        evento.setHoraCierre(Time.valueOf("12:00:00"));
        Empleado encargado = new Empleado("John Doe", 0, 'f', null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);    
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date fecha;

        try {
            fecha = dateFormat.parse("2022-10-01");
        } catch (ParseException e) {
            // Handle parse exception
            e.printStackTrace();
            return;
        }
        evento.setFecha(fecha);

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