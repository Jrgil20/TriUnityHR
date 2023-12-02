package triunityhr.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HorarioLaboralTest {

    @Test
    public void testCalcularCumplimiento() {
        // Arrange
        Time inicio = new Time(9, 0, 0);
        Time fin = new Time(17, 0, 0);
        Time entrada = new Time(8, 45, 0);
        Time salida = new Time(17, 15, 0);
        int horasExtra = 2;
        HorarioLaboral horario = new HorarioLaboral(inicio, fin, entrada, salida, horasExtra);
        
        // Act
        int cumplimiento = horario.calcularCumplimiento();
        
        // Assert
        assertEquals(30, cumplimiento);
    }
}