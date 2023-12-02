package triunityhr.model;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SalarioTest {

    @Test
    public void testAgregarBono() {
        // Arrange
        double salarioBase = 1000.0;
        Bono bono = new Bono("Bono de productividad", 200.0);
        Salario salario = new Salario(salarioBase, new Bono[]{}, new Deduccion[]{});

        // Act
        salario.agregarBono(bono);

        // Assert
        assertEquals(1, salario.getBonos().size());
        assertTrue(salario.getBonos().contains(bono));
    }

    @Test
    public void testEliminarBono() {
        // Arrange
        double salarioBase = 1000.0;
        Bono bono = new Bono("Bono de productividad", 200.0);
        Salario salario = new Salario(salarioBase, new Bono[]{bono}, new Deduccion[]{});

        // Act
        salario.eliminarBono(bono);

        // Assert
        assertEquals(0, salario.getBonos().size());
        assertFalse(salario.getBonos().contains(bono));
    }

    @Test
    public void testAgregarDeduccion() {
        // Arrange
        double salarioBase = 1000.0;
        Deduccion deduccion = new Deduccion("Impuesto sobre la renta", 150.0);
        Salario salario = new Salario(salarioBase, new Bono[]{}, new Deduccion[]{});

        // Act
        salario.agregarDeduccion(deduccion);

        // Assert
        assertEquals(1, salario.getDeducciones().size());
        assertTrue(salario.getDeducciones().contains(deduccion));
    }

    @Test
    public void testEliminarDeduccion() {
        // Arrange
        double salarioBase = 1000.0;
        Deduccion deduccion = new Deduccion("Impuesto sobre la renta", 150.0);
        Salario salario = new Salario(salarioBase, new Bono[]{}, new Deduccion[]{deduccion});

        // Act
        salario.eliminarDeduccion(deduccion);

        // Assert
        assertEquals(0, salario.getDeducciones().size());
        assertFalse(salario.getDeducciones().contains(deduccion));
    }

    @Test
    public void testTotalBonos() {
        // Arrange
        double salarioBase = 1000.0;
        Bono bono1 = new Bono("Bono de productividad", 200.0);
        Bono bono2 = new Bono("Bono de puntualidad", 100.0);
        Salario salario = new Salario(salarioBase, new Bono[]{bono1, bono2}, new Deduccion[]{});

        // Act
        double totalBonos = salario.totalBonos();

        // Assert
        assertEquals(300.0, totalBonos);
    }

    @Test
    public void testTotalImpuestos() {
        // Arrange
        double salarioBase = 1000.0;
        Deduccion deduccion1 = new Deduccion("Impuesto sobre la renta", 150.0);
        Deduccion deduccion2 = new Deduccion("Impuesto sobre ventas", 50.0);
        Deduccion deduccion3 = new Deduccion("Seguro social", 100.0);
        Salario salario = new Salario(salarioBase, new Bono[]{}, new Deduccion[]{deduccion1, deduccion2, deduccion3});

        // Act
        double totalImpuestos = salario.totalImpuestos();

        // Assert
        assertEquals(200.0, totalImpuestos);
    }

    @Test
    public void testTotalDeducciones() {
        // Arrange
        double salarioBase = 1000.0;
        Deduccion deduccion1 = new Deduccion("Impuesto sobre la renta", 150.0);
        Deduccion deduccion2 = new Deduccion("Seguro social", 100.0);
        Salario salario = new Salario(salarioBase, new Bono[]{}, new Deduccion[]{deduccion1, deduccion2});

        // Act
        double totalDeducciones = salario.totalDeducciones();

        // Assert
        assertEquals(250.0, totalDeducciones);
    }

    @Test
    public void testCalcularSalarioBruto() {
        // Arrange
        double salarioBase = 1000.0;
        Bono bono1 = new Bono("Bono de productividad", 200.0);
        Bono bono2 = new Bono("Bono de puntualidad", 100.0);
        Salario salario = new Salario(salarioBase, new Bono[]{bono1, bono2}, new Deduccion[]{});

        // Act
        double salarioBruto = salario.calcularSalarioBruto();

        // Assert
        assertEquals(1300.0, salarioBruto);
    }

    @Test
    public void testCalcularSalarioNeto() {
        // Arrange
        double salarioBase = 1000.0;
        Bono bono1 = new Bono("Bono de productividad", 200.0);
        Bono bono2 = new Bono("Bono de puntualidad", 100.0);
        Deducion deduccion1 = new Deducion("Impuesto sobre la renta", 150.0);
        Deducion deduccion2 = new Deducionn("Seguro social", 100.0);
        Salario salario = new Salario(salarioBase, new Bono[]{bono1, bono2}, new Deducion[]{deduccion1, deduccion2});

        // Act
        double salarioNeto = salario.calcularSalarioNeto();

        // Assert
        assertEquals(1050.0, salarioNeto);
    }
}