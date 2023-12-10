package test.java;

import org.junit.jupiter.api.Test;

import triunityhr.model.Persona;

import static org.junit.jupiter.api.Assertions.*;

public class PersonaTest {
    
    @Test
    public void testGetNombre() {
        Persona persona = new Persona("John Doe", 30, 'M', "USA", 123456789, "123 Main St", "1234567890", "johndoe@example.com", "Single", "Bachelor's Degree", "Software Engineer");
        assertEquals("John Doe", persona.getNombre());
    }
    
    @Test
    public void testSetNombre() {
        Persona persona = new Persona("John Doe", 30, 'M', "USA", 123456789, "123 Main St", "1234567890", "johndoe@example.com", "Single", "Bachelor's Degree", "Software Engineer");
        persona.setNombre("Jane Smith");
        assertEquals("Jane Smith", persona.getNombre());
    }
    
    
    // Add more test methods for other getters and setters
    
    // Add more test methods for other functionalities of the Persona class
    
}