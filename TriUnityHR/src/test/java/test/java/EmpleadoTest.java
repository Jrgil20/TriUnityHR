package test.java;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import triunityhr.model.Contrato;
import triunityhr.model.Empleado;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EmpleadoTest {

    private Empleado empleado;

    @BeforeEach
    public void setUp() {
        String nombre = "John Doe";
        int edad = 30;
        char sexo = 'M';
        String nacionalidad = "USA";
        int identificacion = 123456789;
        String direccion = "123 Main St";
        String telefono = "555-1234";
        String correo = "john.doe@example.com";
        String estadoCivil = "Soltero";
        String escolaridad = "Universidad";
        String profesion = "Ingeniero";
        String iDdeEmpleado = "E001";
        ArrayList<String> experienciaLaboral = new ArrayList<>();
        String fechaDeContratacion = "2022-01-01";
        Set<Contrato> contratos = new HashSet<>();
        ArrayList<String> habilidades = new ArrayList<>();
        String departamento = "Ventas";
        ArrayList<String> beneficios = new ArrayList<>();
        ArrayList<String> reconocimientos = new ArrayList<>();
        String puesto = "Vendedor";

        empleado = new Empleado(nombre, edad, sexo, nacionalidad, identificacion, direccion, telefono, correo,
                estadoCivil, escolaridad, profesion, iDdeEmpleado, experienciaLaboral, fechaDeContratacion,
                contratos, habilidades, departamento, beneficios, reconocimientos, puesto);
    }

    @Test
    public void testGetIDdeEmpleado() {
        // Arrange
        String expectedID = "E001";

        // Act
        String actualID = empleado.getIDdeEmpleado();

        // Assert
        assertEquals(expectedID, actualID);
    }

    @Test
    public void testSetIDdeEmpleado() {
        // Arrange
        String newID = "E002";

        // Act
        empleado.setIDdeEmpleado(newID);

        // Assert
        assertEquals(newID, empleado.getIDdeEmpleado());
    }

    @Test
    public void testGetExperienciaLaboral() {
        // Arrange
        ArrayList<String> expectedExperienciaLaboral = new ArrayList<>();

        // Act
        ArrayList<String> actualExperienciaLaboral = empleado.getExperienciaLaboral();

        // Assert
        assertEquals(expectedExperienciaLaboral, actualExperienciaLaboral);
    }

    @Test
    public void testSetExperienciaLaboral() {
        // Arrange
        ArrayList<String> newExperienciaLaboral = new ArrayList<>();
        newExperienciaLaboral.add("Experiencia 1");
        newExperienciaLaboral.add("Experiencia 2");

        // Act
        empleado.setExperienciaLaboral(newExperienciaLaboral);

        // Assert
        assertEquals(newExperienciaLaboral, empleado.getExperienciaLaboral());
    }

    // Repite el mismo patrón para los demás getters y setters

}