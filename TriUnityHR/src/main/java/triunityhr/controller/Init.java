package triunityhr.controller;

import java.util.ArrayList;

import triunityhr.model.*;

public class Init {
        private Empresa empresa;

        public Init() {
                // Create an instance of the Empresa class
                int idEmpresa = 0;
                String nombreEmpresa = "triunityhr.TriUnityHR";
                String direccionEmpresa = "com.triunityhr";
                empresa = new Empresa(idEmpresa, nombreEmpresa, direccionEmpresa);

                // create an instance of the Departamento class
                String nombreDepartamento = "Departamento de Pruebas";
                Departamento dependeDe = null;
                String idDepartamento = "D001";
                String[] contacto = { "" };
                Departamento departamento = new Departamento(nombreDepartamento, dependeDe, idDepartamento, contacto,
                                null);

                empresa.agregarDepartamento(departamento);

                // create an instance of the Gerente class
                Gerente jefeDepartamento = new Gerente("John Doe", 30, 'M', "extranjero", 123456789, "123 Main St",
                                "555-1234",
                                "john.doe@example.com",
                                "Soltero", "Universidad", "Ingeniero", "E001", new ArrayList<>(), "2022-01-01",
                                new ArrayList<>(), "Ventas", new ArrayList<>(), new ArrayList<>(),
                                "Jefe de Departamento");

                departamento.setJefeDepartamento(jefeDepartamento);

                // create an instance of the Empleado class
                Empleado empleado = new Empleado("Jane Doe", 25, 'F', "extranjero", 987654321, "123 Main St",
                                "555-4321",
                                "jane.doe@example.com", "Soltera", "Universidad", "Licenciada", "E002",
                                new ArrayList<>(), "2022-01-01",
                                null, nombreDepartamento, null, null, idDepartamento);

        }

        public Empresa getEmpresa() {
                return this.empresa;
        }

}