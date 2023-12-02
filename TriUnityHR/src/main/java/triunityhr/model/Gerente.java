package triunityhr.model;

import java.util.ArrayList;
import java.util.Set;
import java.util.Date;

public class Gerente extends Empleado {
    // Atributos
    private Set<Permiso> Permisos;

    // Constructor
    public Gerente(String nombre,int edad, char sexo, String Nacionalidad, int Identificacion,
    String direccion, String telefono, String correo, String estadoCivil, String escolaridad, 
    String profesion, String iDdeEmpleado, ArrayList<String> experienciaLaboral, 
    String fechaDeContratacion, ArrayList<String> contratos, ArrayList<String> habilidades, 
    String departamento, ArrayList<String> beneficios, ArrayList<String> reconocimientos,
    String puesto,Set<Permiso> Permisos) {
        super( nombre, edad, sexo, Nacionalidad, Identificacion, direccion, telefono, correo, estadoCivil, escolaridad, profesion, iDdeEmpleado, experienciaLaboral, fechaDeContratacion, contratos, habilidades, departamento, beneficios, reconocimientos, puesto);
        this.Permisos = Permisos;
    }

    // Getters y Setters
    public Set<Permiso> getPermisos() {
        return Permisos;
    }

    public void setPermisos(Set<Permiso> permisos) {
        Permisos = permisos;
    }
    
    public void asignarTarea(){
        //acciones respecto a la asignación de la tarea del empleado        
    }
    
    public Evento planificarEvento(){
        Evento event;
        //event.setEncargado(); <----- falta ver la integración del empleado        
        event.setFecha(/*falta el parametro de la fecha*/);
        event.setHoraInicio(/*falta el parametro de la hora de inicio*/);
        event.setHoraCierre(/*falta el parametro de la hora de cierre*/);
        event.setLugar(/*falta el parametro String del lugar*/);
        event.setNombre(/*falta el parametro String del nombre del evento*/);                
        return event;
    }
    
    public void crearEncuesta(){
        Evaluacion encuesta;
        encuesta.setCriterios(/*falta el parametro String de los criterios*/);
        encuesta.setFechaDeEvaluacion(/*falta el parametro de la fecha*/);
        encuesta.setIdEvaluacion(/*falta el parametro int del id*/);
        encuesta.setResultado(/*falta el parametro String del resultado*/);
        
        //Falta la logica de como se almacenara la encuesta        
    }
    
}
