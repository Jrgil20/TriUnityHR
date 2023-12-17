package test.java;

import org.junit.jupiter.api.Test;

import triunityhr.model.Bono;

import static org.junit.jupiter.api.Assertions.*;

public class BonoTest {
    
    @Test
    public void testGetNombre() {
        Bono bono = new Bono("Bono de Navidad", 1000.0, "25/12/2021", true);
        assertEquals("Bono de Navidad", bono.getNombre());
    }
    
    @Test
    public void testSetNombre() {
        Bono bono = new Bono("Bono de Navidad", 1000.0, "25/12/2021", true);
        bono.setNombre("Bono de Fin de Año");
        assertEquals("Bono de Fin de Año", bono.getNombre());
    }
    
    @Test
    public void testGetMonto() {
        Bono bono = new Bono("Bono de Navidad", 1000.0, "25/12/2021", true);
        assertEquals(1000.0, bono.getMonto());
    }
    
    @Test
    public void testSetMonto() {
        Bono bono = new Bono("Bono de Navidad", 1000.0, "25/12/2021", true);
        bono.setMonto(1500.0);
        assertEquals(1500.0, bono.getMonto());
    }
    
    @Test
    public void testGetFechaDeEntrega() {
        Bono bono = new Bono("Bono de Navidad", 1000.0, "25/12/2021", true);
        assertEquals("25/12/2021", bono.getFechaDeEntrega());
    }
    
    @Test
    public void testSetFechaDeEntrega() {
        Bono bono = new Bono("Bono de Navidad", 1000.0, "25/12/2021", true);
        bono.setFechaDeEntrega("31/12/2021");
        assertEquals("31/12/2021", bono.getFechaDeEntrega());
    }
    
    @Test
    public void testIsRecurrente() {
        Bono bono = new Bono("Bono de Navidad", 1000.0, "25/12/2021", true);
        assertTrue(bono.isRecurrente());
    }
    
    @Test
    public void testSetRecurrente() {
        Bono bono = new Bono("Bono de Navidad", 1000.0, "25/12/2021", true);
        bono.setRecurrente(false);
        assertFalse(bono.isRecurrente());
    }
    
}