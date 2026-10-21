package test.java;

import org.junit.jupiter.api.Test;
import triunityhr.model.HorarioLaboral;

import static org.junit.jupiter.api.Assertions.*;
import java.sql.Time;

public class HorarioLaboralTest {

    @Test
    public void testCalcularCumplimiento() {
        // Arrange
        Time inicio = Time.valueOf("09:00:00");
        Time fin = Time.valueOf("17:00:00");
        Time entrada = Time.valueOf("08:45:00");
        Time salida = Time.valueOf("17:15:00");
        int horasExtra = 2;
        HorarioLaboral horario = new HorarioLaboral(inicio, fin, entrada, salida, horasExtra);

        // Act
        Boolean cumplimiento = horario.calcularCumplimiento();

        // Assert
        assertEquals(true, cumplimiento);
    }

    @Test
    public void testRegistrarHorasExtra0() {
        // Arrange: mismo horario de inicio y fin, sin horas extras
        Time inicio = Time.valueOf("09:00:00");
        Time fin = Time.valueOf("17:00:00");
        Time entrada = Time.valueOf("09:00:00");
        Time salida = Time.valueOf("17:00:00");
        int horasExtra = 0;
        HorarioLaboral horario = new HorarioLaboral(inicio, fin, entrada, salida, horasExtra);

        // Act
        horario.registrarHorasExtra();

        // Assert
        assertEquals(0, horario.getHorasExtra());
    }

    @Test
    public void testRegistrarHorasExtraConFraccionRedondeoAbajo() {
        // Arrange: 15 minutos extra (se redondea a 0)
        Time inicio = Time.valueOf("09:00:00");
        Time fin = Time.valueOf("17:00:00");
        Time entrada = Time.valueOf("09:00:00");
        Time salida = Time.valueOf("17:15:00");
        int horasExtra = 0;
        HorarioLaboral horario = new HorarioLaboral(inicio, fin, entrada, salida, horasExtra);

        // Act
        horario.registrarHorasExtra();

        // Assert
        assertEquals(0, horario.getHorasExtra());
    }

    @Test
    public void testRegistrarHorasExtra1() {
        // Arrange: 1 hora extra exacta (08:00 a 17:00 vs 09:00 a 17:00)
        Time inicio = Time.valueOf("09:00:00");
        Time fin = Time.valueOf("17:00:00");
        Time entrada = Time.valueOf("08:00:00");
        Time salida = Time.valueOf("17:00:00");
        int horasExtra = 0;
        HorarioLaboral horario = new HorarioLaboral(inicio, fin, entrada, salida, horasExtra);

        // Act
        horario.registrarHorasExtra();

        // Assert
        assertEquals(1, horario.getHorasExtra());
    }

    @Test
    public void testRegistrarHorasExtraRedondeoArriba() {
        // Arrange: 1 hora y 45 minutos extra (105 min -> se redondea a 2 horas)
        Time inicio = Time.valueOf("09:00:00");
        Time fin = Time.valueOf("17:00:00");
        Time entrada = Time.valueOf("08:00:00");
        Time salida = Time.valueOf("17:45:00");
        int horasExtra = 0;
        HorarioLaboral horario = new HorarioLaboral(inicio, fin, entrada, salida, horasExtra);

        // Act
        horario.registrarHorasExtra();

        // Assert
        assertEquals(2, horario.getHorasExtra());
    }

    @Test
    public void testRegistrarHorasExtraAcumulacion() {
        // Arrange: ya cuenta con 2 horas extra, suma 1 hora adicional
        Time inicio = Time.valueOf("09:00:00");
        Time fin = Time.valueOf("17:00:00");
        Time entrada = Time.valueOf("08:00:00");
        Time salida = Time.valueOf("17:00:00");
        int horasExtra = 2;
        HorarioLaboral horario = new HorarioLaboral(inicio, fin, entrada, salida, horasExtra);

        // Act
        horario.registrarHorasExtra();

        // Assert: 2 previas + 1 nueva = 3
        assertEquals(3, horario.getHorasExtra());
    }
}