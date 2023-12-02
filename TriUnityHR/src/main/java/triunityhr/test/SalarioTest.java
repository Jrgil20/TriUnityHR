package triunityhr.test;


import org.junit.jupiter.api.Test;

import triunityhr.model.Bono;
import triunityhr.model.Deduccion;
import triunityhr.model.Salario;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;

public class SalarioTest {

    @Test
    public void testAgregarBono() {
        // Arrange
        double salarioBase = 1000.0;
        Bono bono = new Bono("Bono de productividad", 200.0, null, false);
        Set<Bono> bonos = new HashSet<Bono>();
        Set<Deduccion> deducciones = new HashSet<Deduccion>();
        Salario salario = new Salario(salarioBase, bonos, deducciones);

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
        Bono bono = new Bono("Bono de productividad", 200.0, null, false);
        Set<Bono> bonos = new HashSet<Bono>();
        Set<Deduccion> deducciones = new HashSet<Deduccion>();
        Salario salario = new Salario(salarioBase, bonos, deducciones);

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
        Deduccion deduccion = new Deduccion("Impuesto sobre la renta", null, 0, 150.0);
        Set<Bono> bonos = new HashSet<Bono>();
        Set<Deduccion> deducciones = new HashSet<Deduccion>();
        Salario salario = new Salario(salarioBase, bonos, deducciones);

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
        Deduccion deduccion = new Deduccion("Impuesto sobre la renta", "Impuesto", 0, 150.0);
        Set<Bono> bonos = new HashSet<Bono>();
        Set<Deduccion> deducciones = new HashSet<Deduccion>();
        Salario salario = new Salario(salarioBase, bonos, deducciones);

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
        Bono bono1 = new Bono("Bono de productividad", 200.0, null, false);
        Bono bono2 = new Bono("Bono de puntualidad", 100.0, null, false);
        Set<Bono> bonos = new HashSet<Bono>();
        Set<Deduccion> deducciones = new HashSet<Deduccion>();
        Salario salario = new Salario(salarioBase, bonos, deducciones);

        // Act
        salario.agregarBono(bono1);
        salario.agregarBono(bono2);
        double totalBonos = salario.totalBonos();

        // Assert
        assertEquals(300.0, totalBonos);
    }

    @Test
    public void testTotalImpuestos() {
        // Arrange
        double salarioBase = 1000.0;
        Deduccion deduccion1 = new Deduccion("Impuesto sobre la renta", "impuesto", 0, 150.0);
        Deduccion deduccion2 = new Deduccion("Impuesto sobre ventas", "impuesto", 0, 50.0);
        Deduccion deduccion3 = new Deduccion("Seguro social", "impuesto", 0, 100.0);
        Set<Bono> bonos = new HashSet<Bono>();
        Set<Deduccion> deducciones = new HashSet<Deduccion>();
        Salario salario = new Salario(salarioBase, bonos, deducciones);

        // Act
        salario.agregarDeduccion(deduccion1);
        salario.agregarDeduccion(deduccion2);
        salario.agregarDeduccion(deduccion3);
        double totalImpuestos = salario.totalImpuestos();

        // Assert
        assertEquals(200.0, totalImpuestos);
    }

    @Test
    public void testTotalDeducciones() {
        // Arrange
        double salarioBase = 1000.0;
        Deduccion deduccion1 = new Deduccion("Impuesto sobre la renta", "Impuesto", 0, 150.0);
        Deduccion deduccion2 = new Deduccion("Seguro social", "Seguro", 0, 100.0);
        Set<Bono> bonos = new HashSet<Bono>();
        Set<Deduccion> deducciones = new HashSet<Deduccion>();
        Salario salario = new Salario(salarioBase, bonos, deducciones);

        // Act
        salario.agregarDeduccion(deduccion1);
        salario.agregarDeduccion(deduccion2);
        double totalDeducciones = salario.totalDeducciones();

        // Assert
        assertEquals(250.0, totalDeducciones);
    }


    @Test
    public void testCalcularSalarioBruto() {
        // Arrange
        double salarioBase = 1000.0;
        Bono bono1 = new Bono("Bono de productividad", 200.0, null, false);
        Bono bono2 = new Bono("Bono de puntualidad", 100.0, null, false);
        Set<Bono> bonos = new HashSet<Bono>();
        Set<Deduccion> deducciones = new HashSet<Deduccion>();
        Salario salario = new Salario(salarioBase, bonos, deducciones);

        // Act
        salario.agregarBono(bono1);
        salario.agregarBono(bono2);
        double salarioBruto = salario.calcularSalariobruto();

        // Assert
        assertEquals(1300.0, salarioBruto);
    }

    @Test
    public void testCalcularSalarioNeto() {
        // Arrange
        double salarioBase = 1000.0;
        Bono bono1 = new Bono("Bono de productividad", 200.0, null, false);
        Bono bono2 = new Bono("Bono de puntualidad", 100.0, null, false);
        Deduccion deduccion1 = new Deduccion("Impuesto sobre la renta", "Impuesto", 0, 150.0);
        Deduccion deduccion2 = new Deduccion("Seguro social", null, 0, 100.0);
        Set<Bono> bonos = new HashSet<>();
        Set<Deduccion> deducciones = new HashSet<>();
        Salario salario = new Salario(salarioBase, bonos, deducciones);

        // Act
        salario.agregarBono(bono1);
        salario.agregarBono(bono2);
        salario.agregarDeduccion(deduccion1);
        salario.agregarDeduccion(deduccion2);
        double salarioNeto = salario.calcularSalarioNeto();

        // Assert
        assertEquals(1050.0, salarioNeto);
    }
}