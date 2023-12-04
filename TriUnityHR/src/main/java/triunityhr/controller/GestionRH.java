package triunityhr.controller;

import java.sql.Date;
import java.sql.Time;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import triunityhr.model.Empresa;
import triunityhr.model.Contrato;
import triunityhr.model.Departamento;
import triunityhr.model.Empleado;
import triunityhr.model.Evento;

public class GestionRH implements Employee {

    private Departamento elegirDepartamento(Empresa empresa,String idDepartamento) {
        // Create an instance of the Empresa class
        // Recorrer todos los departamentos
        for (Departamento departamento : empresa.getListaDepartamentos()) {
            // Verificar si el id del departamento coincide
            if (departamento.getIdDepartamento().equals(idDepartamento)) {
                return departamento; // Retornar el departamento encontrado
            }
        }
        return null; // Retornar null si no se encuentra el departamento
    }
/* 
    public void AgregarEmpleado() {
        // Elegir un departamento de la empresa
        Departamento departamento = elegirDepartamento();

        // Crear un nuevo empleado
        Empleado empleado = null;
        try {
            
            String nombreAux = null; // Asignar el valor correspondiente
            int edadAux = 0; // Asignar el valor correspondiente
            char sexoAux = 'N'; // Asignar el valor correspondiente
            String nacionalidadAux = null; // Asignar el valor correspondiente
            int identificacionAux = 0; // Asignar el valor correspondiente
            String direccionAux = null; // Asignar el valor correspondiente
            String telefonoAux = null; // Asignar el valor correspondiente
            String correoAux = null; // Asignar el valor correspondiente
            String estadoCivilAux = null; // Asignar el valor correspondiente
            String escolaridadAux = null; // Asignar el valor correspondiente
            String profesionAux = null; // Asignar el valor correspondiente
            String idEmpleadoAux = null; // Asignar el valor correspondiente
            ArrayList<String> experienciaLaboralAux = new ArrayList<>(); // Asignar el valor correspondiente
            String fechaContratacionAux = null; // Asignar el valor correspondiente
            Set<Contrato> contratosAux = new HashSet<>(); // Asignar el valor correspondiente
            ArrayList<String> habilidadesAux = new ArrayList<>(); // Asignar el valor correspondiente
            ArrayList<String> beneficiosAux = new ArrayList<>(); // Asignar el valor correspondiente
            ArrayList<String> reconocimientosAux = new ArrayList<>(); // Asignar el valor correspondiente
            String puestoAux = null; // Asignar el valor correspondiente

            // Crear un nuevo empleado
            empleado = new Empleado(nombreAux, edadAux, sexoAux, nacionalidadAux, identificacionAux, direccionAux, telefonoAux, correoAux, estadoCivilAux, escolaridadAux, profesionAux, idEmpleadoAux, experienciaLaboralAux, fechaContratacionAux, contratosAux, habilidadesAux, puestoAux, beneficiosAux, reconocimientosAux, puestoAux);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Agregar el empleado al departamento
        departamento.agregarEmpleado(empleado);

        // Crear un nuevo evento
        String nombreEvent = ("Incorporación de " + empleado.getNombre());
        Time horaInicioEvent = null;
        Time horaCierre = null;
        Empleado encargado = null;
        Date fecha = null;
        String lugar = null;
        Evento eventIncorporacionDeEmpleado = null;
        try {
            horaInicioEvent = Time.valueOf("09:00:00"); // Inicio a las 9 am
            horaCierre = Time.valueOf("17:00:00"); // Cierre a las 5 pm
            encargado = null; // Asignar el valor correspondiente
            fecha = null; // Asignar el valor correspondiente
            lugar = null; // Asignar el valor correspondiente
            eventIncorporacionDeEmpleado = new Evento(nombreEvent, horaInicioEvent, horaCierre, encargado, fecha, lugar);
        } catch (Exception e) {
            // Manejar la excepción
        }
    }

    public void DespedirEmpleado() {
        // Elegir un departamento de la empresa
        Departamento departamento = elegirDepartamento();

        // Elegir un empleado del departamento
        String idEmpleado = null; // Asignar el valor correspondiente
        Empleado empleado = buscarEmpleado(departamento, idEmpleado);

        // Crear un nuevo evento
        String nombreEvent = ("Despido de " + empleado.getNombre());
        Time horaInicioEvent = null;
        Time horaCierre = null;
        Empleado encargado = null;
        Date fecha = null;
        String lugar = null;
        Evento eventDespidoDeEmpleado = null;
        try {
            horaInicioEvent = Time.valueOf("09:00:00"); // Inicio a las 9 am
            horaCierre = Time.valueOf("17:00:00"); // Cierre a las 5 pm
            encargado = null; // Asignar el valor correspondiente
            fecha = null; // Asignar el valor correspondiente
            lugar = null; // Asignar el valor correspondiente
            eventDespidoDeEmpleado = new Evento(nombreEvent, horaInicioEvent, horaCierre, encargado, fecha, lugar);
        } catch (Exception e) {
            // Manejar la excepción
        }
    }

    public void CambiarEmpleadoDeDepartamento() {
        // Elegir un departamento de la empresa
        Departamento departamento = elegirDepartamento();

        // Elegir un empleado del departamento
        String idEmpleado = null; // Asignar el valor correspondiente
        Empleado empleado = buscarEmpleado(departamento, idEmpleado);

        // Elegir un nuevo departamento de la empresa
        Departamento nuevoDepartamento = elegirDepartamento();

        // Cambiar el empleado de departamento
        departamento.eliminarEmpleado(empleado);
        nuevoDepartamento.agregarEmpleado(empleado);

    }

    public void CambiarEmpleadoDePuesto() {
        // Elegir un departamento de la empresa
        Departamento departamento = elegirDepartamento();

        // Elegir un empleado del departamento
        String idEmpleado = null; // Asignar el valor correspondiente
        Empleado empleado = buscarEmpleado(departamento, idEmpleado);

        // Elegir un nuevo puesto para el empleado
        String nuevoPuesto = null; // Asignar el valor correspondiente
        empleado.setPuesto(nuevoPuesto);

        
    }

    public void CambiarEmpleadoDeHorario() {
        // Elegir un departamento de la empresa
        Departamento departamento = elegirDepartamento();

        // Elegir un empleado del departamento
        String idEmpleado = null; // Asignar el valor correspondiente
        Empleado empleado = buscarEmpleado(departamento, idEmpleado);

        // Elegir un nuevo horario para el empleado
        String nuevoHorario = null; // Asignar el valor correspondiente
    }

    public void CambiarEmpleadoDeSalario() {
        // Elegir un departamento de la empresa
        Departamento departamento = elegirDepartamento();

        // Elegir un empleado del departamento
        String idEmpleado = null; // Asignar el valor correspondiente
        Empleado empleado = buscarEmpleado(departamento, idEmpleado);

        // Elegir un nuevo salario para el empleado
        double nuevoSalario = 0; // Asignar el valor correspondiente
    }
*/
}
