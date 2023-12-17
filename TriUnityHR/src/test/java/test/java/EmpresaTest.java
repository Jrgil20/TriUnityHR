package test.java;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import triunityhr.model.Empresa;
import triunityhr.model.Gerente;
import triunityhr.model.Departamento;
import triunityhr.model.Informe;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class EmpresaTest {

    private Empresa empresa;


    @BeforeEach
    public void setUp() {
        // Arrange
        int idEmpresa = 1;
        String nombreEmpresa = "Empresa de Pruebas";
        String direccionEmpresa = "Calle de Pruebas, 123";
        empresa = new Empresa(idEmpresa, nombreEmpresa, direccionEmpresa);

        }

        @Test
        public void testAgregarDepartamento() {
            // Arrange
            String nombreDepartamento = "Departamento de Pruebas";
            Departamento dependeDe = null;
            String idDepartamento = "D001";
            String[] contacto = {"contacto1@example.com", "contacto2@example.com"};
            Gerente jefeDepartamento = new Gerente("Jefe", 0, 'M', "Departamento", 0, "jefe@example.com", idDepartamento, idDepartamento, idDepartamento, idDepartamento, idDepartamento, idDepartamento, null, idDepartamento, null, null, null, null, idDepartamento);
            Departamento departamento = new Departamento(nombreDepartamento, dependeDe, idDepartamento, contacto, jefeDepartamento);


            // Act
            empresa.agregarDepartamento(departamento);

            // Assert
            assertTrue(empresa.getListaDepartamentos().contains(departamento));
        }

    @Test
    public void testGenerarInforme() {
        // Arrange
        int idInforme = 1;
        String datosInforme = "Datos de prueba";
        String analisisInforme = "Análisis de prueba";

        // Act
        Informe informe = empresa.generarInforme(idInforme, new Date(), datosInforme, analisisInforme);

        // Assert
        assertNotNull(informe);
        assertEquals(idInforme, informe.getId());
        assertEquals(datosInforme, informe.getDatos());
        assertEquals(analisisInforme, informe.getAnalisis());
    }
}