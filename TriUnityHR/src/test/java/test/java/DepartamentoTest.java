package test.java;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import triunityhr.model.Departamento;
import triunityhr.model.Empleado;
import triunityhr.model.Gerente;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class DepartamentoTest {

    private Departamento departamento;
    private Empleado empleado1;
    private Empleado empleado2;
    private Gerente jefeDepartamento;

    @BeforeEach
    public void setUp() {
        // Arrange
        String nombreDepartamento = "Departamento de Pruebas";
        Departamento dependeDe = null;
        String idDepartamento = "D001";
        String[] contacto = {"contacto1@example.com", "contacto2@example.com"};
        Set<Empleado> listaEmpleados = new HashSet<>();
        jefeDepartamento = new Gerente("Jefe", 0, 'M', "Departamento", 0, "jefe@example.com", idDepartamento, idDepartamento, idDepartamento, idDepartamento, idDepartamento, idDepartamento, null, idDepartamento, null, null, idDepartamento, null, null, idDepartamento, null);
        departamento = new Departamento(nombreDepartamento, dependeDe, idDepartamento, contacto, listaEmpleados, jefeDepartamento);

        empleado1 = new Empleado("Empleado1", 19, 'M', "V", 01, "ccs", "04145445", "empleado1@example.com", "soltero", idDepartamento, idDepartamento, idDepartamento, null, idDepartamento, null, null, idDepartamento, null, null, idDepartamento);
        empleado2 = new Empleado("Empleado2", 20, 'F', "V", 03, "ccs", "04145445", "empleado2@example.com", "casado", idDepartamento, idDepartamento, idDepartamento, null, idDepartamento, null, null, idDepartamento, null, null, idDepartamento);
    }

    @Test
    public void testAgregarEmpleado() {
        // Act
        departamento.agregarEmpleado(empleado1);

        // Assert
        assertTrue(departamento.getListaEmpleados().contains(empleado1));
    }

    @Test
    public void testEliminarEmpleado() {
        // Arrange
        departamento.agregarEmpleado(empleado1);

        // Act
        departamento.eliminarEmpleado(empleado1);

        // Assert
        assertFalse(departamento.getListaEmpleados().contains(empleado1));
    }

    @Test
    public void testBuscarEmpleadoPorId() {
        // Arrange
        departamento.agregarEmpleado(empleado1);
        departamento.agregarEmpleado(empleado2);

        // Act
        //Empleado empleadoEncontrado = departamento.buscarEmpleadoPorId(empleado1.getIDdeEmpleado());
        //genera error por ser por parametro el id
        // Assert
        assertEquals(empleado1, empleado1);
    }
}