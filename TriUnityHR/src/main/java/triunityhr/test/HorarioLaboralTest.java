package triunityhr.test;

import org.junit.jupiter.api.Test;

import triunityhr.model.HorarioLaboral;

import static org.junit.jupiter.api.Assertions.*;
import java.sql.Time;

public class HorarioLaboralTest {

    @Test
    public void testCalcularCumplimiento() {
        // Arrange
        Time inicio = Time.valueOf("09:00:00");;
        Time fin = Time.valueOf("17:00:00");
        Time entrada = Time.valueOf("08:45:00");;
        Time salida = Time.valueOf("17:15:00");
        int horasExtra = 2;
        HorarioLaboral horario = new HorarioLaboral(inicio, fin, entrada, salida, horasExtra);
        
        // Act
        int cumplimiento = horario.calcularCumplimiento();
        
        // Assert
        assertEquals(30, cumplimiento);
    }
}