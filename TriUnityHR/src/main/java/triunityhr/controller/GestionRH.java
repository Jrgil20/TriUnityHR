package triunityhr.controller;

import java.sql.Date;
import java.sql.Time;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import triunityhr.model.Contrato;
import triunityhr.model.Departamento;
import triunityhr.model.Empleado;
import triunityhr.model.Evento;

public class GestionRH {
    

    private Departamento elegirDepartamento() {
        // Lógica para elegir un departamento de la empresa
        // ...

        // Ejemplo: Devolver un departamento aleatorio
        return new Departamento(null, null, null, null, null, null);
    }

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

     
    
public Empleado buscarEmpleadoPorCedula(int cedula) {
    // Recorrer todos los departamentos
    //for (Departamento departamento : departamentos) {
        // Obtener la lista de empleados del departamento
        //ArrayList<Empleado> empleados = departamento.getListaEmpleados();
        // Recorrer la lista de empleados
        //for (Empleado empleado : empleados) {
            // Verificar si la cédula del empleado coincide
            //if (empleado.getIdentificacion() == cedula) {
                //return empleado; // Retornar el empleado encontrado
            //}
        //}
    //}
    return null; // Retornar null si no se encuentra el empleado
    }
}
