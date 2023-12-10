package test.java;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import triunityhr.model.Empleado;
import triunityhr.model.Evento;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.ParseException;
import java.sql.Time;

public class EventoTest {

    @Test
        public void testGettersAndSetters() {
            // Arrange
            Evento evento = new Evento();

            // Set values using setters
            evento.setNombre("Evento de prueba");
            evento.setHoraInicio(Time.valueOf("10:00:00"));
            evento.setHoraCierre(Time.valueOf("12:00:00"));
            Empleado encargado = new Empleado("John Doe", 0, 'f', null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
            evento.setEncargado(encargado);
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            Date fecha;
            try {
                fecha = dateFormat.parse("2022-10-01");
            } catch (ParseException e) {
                e.printStackTrace();
                return;
            }
            evento.setFecha(fecha);
            evento.setLugar("Conference Room");

            // Act and Assert
            assertEquals("Evento de prueba", evento.getNombre());
            assertEquals(Time.valueOf("10:00:00"), evento.getHoraInicio());
            assertEquals(Time.valueOf("12:00:00"), evento.getHoraCierre());
            assertEquals(encargado, evento.getEncargado());
            assertEquals(fecha, evento.getFecha());
            assertEquals("Conference Room", evento.getLugar());
        }

   
}