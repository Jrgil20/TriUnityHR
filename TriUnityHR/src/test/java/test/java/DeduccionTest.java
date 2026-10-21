package test.java;

import org.junit.jupiter.api.Test;
import triunityhr.model.Deduccion;
import triunityhr.model.Formulario;

import static org.junit.jupiter.api.Assertions.*;

public class DeduccionTest {
    
    @Test
    public void testGetNombre() {
        Deduccion deduccion = new Deduccion("Deduccion de Impuestos", "Porcentaje", 10, 0.0);
        assertEquals("Deduccion de Impuestos", deduccion.getNombre());
    }
    
    @Test
    public void testSetNombre() {
        Deduccion deduccion = new Deduccion("Deduccion de Impuestos", "Porcentaje", 10, 0.0);
        deduccion.setNombre("Deduccion de Seguridad Social");
        assertEquals("Deduccion de Seguridad Social", deduccion.getNombre());
    }
    
    @Test
    public void testGetTipo() {
        Deduccion deduccion = new Deduccion("Deduccion de Impuestos", "Porcentaje", 10, 0.0);
        assertEquals("Porcentaje", deduccion.getTipo());
    }
    
    @Test
    public void testSetTipo() {
        Deduccion deduccion = new Deduccion("Deduccion de Impuestos", "Porcentaje", 10, 0.0);
        deduccion.setTipo("Monto Fijo");
        assertEquals("Monto Fijo", deduccion.getTipo());
    }
    
    @Test
    public void testGetPorcentaje() {
        Deduccion deduccion = new Deduccion("Deduccion de Impuestos", "Porcentaje", 10, 0.0);
        assertEquals(10, deduccion.getPorcentaje());
    }
    
    @Test
    public void testSetPorcentaje() {
        Deduccion deduccion = new Deduccion("Deduccion de Impuestos", "Porcentaje", 10, 0.0);
        deduccion.setPorcentaje(15);
        assertEquals(15, deduccion.getPorcentaje());
    }
    
    @Test
    public void testGetMontoFijo() {
        Deduccion deduccion = new Deduccion("Deduccion de Impuestos", "Porcentaje", 10, 0.0);
        assertEquals(0.0, deduccion.getMontoFijo());
    }
    
    @Test
    public void testSetMontoFijo() {
        Deduccion deduccion = new Deduccion("Deduccion de Impuestos", "Porcentaje", 10, 0.0);
        deduccion.setMontoFijo(500.0);
        assertEquals(500.0, deduccion.getMontoFijo());
    }
    
    @Test
    public void testCalcularValorTotal() {
        Deduccion deduccion = new Deduccion("Deduccion de Impuestos", "Porcentaje", 10, 0.0);
        double deducible = 1000.0;
        double expectedValue = 100.0;
        assertEquals(expectedValue, deduccion.calcularValorTotal(deducible));
    }

    @Test
    public void testGenerarFormulario() {
        Deduccion deduccion = new Deduccion("Seguro Médico", "Porcentaje", 5, 20.0);
        Formulario formulario = deduccion.generarFormulario(101);
        assertNotNull(formulario);
        assertEquals(101, formulario.getId());
        assertEquals("Formulario Seguro Médico", formulario.getNombre());
        assertTrue(formulario.getDescripccion().contains("Seguro Médico"));
        assertFalse(formulario.isEstado());
    }

    @Test
    public void testGenerarFormularioConDescripcionPersonalizada() {
        Deduccion deduccion = new Deduccion("Fondo de Ahorro", "Monto Fijo", 0, 50.0);
        Formulario formulario = deduccion.generarFormulario(102, "Deducción quincenal obligatoria");
        assertNotNull(formulario);
        assertEquals(102, formulario.getId());
        assertEquals("Deducción quincenal obligatoria", formulario.getDescripccion());
    }
}