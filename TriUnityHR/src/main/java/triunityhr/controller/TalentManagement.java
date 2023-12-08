package triunityhr.controller;

import java.sql.Date;
import java.sql.Time;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import triunityhr.model.Empresa;
import triunityhr.model.Contrato;
import triunityhr.model.Deduccion;
import triunityhr.model.Departamento;
import triunityhr.model.Empleado;
import triunityhr.model.Evaluacion;
import triunityhr.model.Evento;

public class TalentManagement implements Employee {

    
    private Departamento elegirDepartamento(Empresa empresa,String idDepartamento) {
        // Recorrer todos los departamentos
        for (Departamento departamento : empresa.getListaDepartamentos()) {
            // Verificar si el id del departamento coincide
            if (departamento.getIdDepartamento().equals(idDepartamento)) {
                return departamento; // Retornar el departamento encontrado
            }
        }
        return null; // Retornar null si no se encuentra el departamento
    }
    
    @Override
    public Empleado buscarEmpleado(Departamento departamento, 
            String idEmpleado){
         for (Empleado empleado : departamento.getListaEmpleados()) {
            // Aquí puedes realizar alguna operación con cada empleado
            if (empleado.getIDdeEmpleado().equals(idEmpleado)) {
                return empleado;
            }
        }
        return null; // Si no se encuentra ningún empleado con el id proporcionado
    }
    
    private void verRecompensas(Empleado empleado){
        //Método que consulta cada una de las recompensas y reconocimientos
        //de un empleado
        
        for(int i = 0; i < empleado.getBeneficios().size(); i++){
            //Recorre todos los beneficios registrados para un empleado
            empleado.getBeneficios().get(i);
        }
        for(int i = 0; i < empleado.getReconocimientos().size(); i++){
            //Recorre todos los reconocimientos registrados para un empleado
            empleado.getReconocimientos().get(i);
        }        
    }
    
    private String indicarDatosRecompensa(Empleado empleado){
        String recompensaOReconocimiento = null; //Asignar el valor correspondiente
        for(int i = 0; i < empleado.getBeneficios().size(); i++){
            if(empleado.getBeneficios().get(i).equals(recompensaOReconocimiento))
                return null;
        }    
        for(int i = 0; i < empleado.getBeneficios().size(); i++){
            if(empleado.getBeneficios().get(i).equals(recompensaOReconocimiento))
                return null;
        }
    
        return recompensaOReconocimiento;
    }
    /* 
    private boolean tieneEvaluaciones(Empleado empleado){
        //Metodo para obtener una lista de evaluaciones que se le 
        //han hecho a un empleado
        ArrayList<Evaluacion> evaluaciones = null; //Asignar un valor conveniente
        ArrayList<Evaluacion> aux = null;
        if(evaluaciones.isEmpty())
            return false;
        else
            return true;
    }  
    
    public void consultarEvaluacion(Empleado empleado){
        //Metodo consultar una evaluacion según un empleado
        ArrayList<Evaluacion> evaluaciones = null; //Asginar valor
        for(Evaluacion evaluacion: evaluaciones){
            //Se muestran las evaluaciones            
        }
        String res = null; //Asginar valor de seleccion
        evaluaciones.get(Integer.parseInt(res));
    }
    
    public void agregarEvaluacion(Empleado empleado){
        //Metodo agregar una evaluacion a un empleado
        
        //Asignar valores a conveniencia
        String resultado = null, comentarios = null, areaEvaluada = null, 
                nombre = null, descripccion = null; 
        int calificacion = 0, id = 0; 
        String[] criterios = null; 
        boolean estado = true;
        LocalDateTime fecha = null;
        
        Evaluacion evaluacion = new Evaluacion(resultado, comentarios, calificacion, 
            criterios, areaEvaluada, id, nombre, 
            fecha, descripccion, estado);
        //Evaluacion.agregarEvaluacion //<-- falta este metodo en Evaluacion
    }
    
    public void modificarEvaluacion(Empleado empleado){
        //Metodo para modificar los datos de una evaluacion
        ArrayList<Evaluacion> evaluaciones = null; //Asginar valor
        for(Evaluacion evaluacion: evaluaciones){
            //Se muestran las evaluaciones            
        }
        String res = null; //Asginar valor de seleccion
        switch(res){
            case "resultado":
                evaluaciones.get(Integer.parseInt(res)).setResultado("");
                break;
            case "comentarios":
                evaluaciones.get(Integer.parseInt(res)).setComentarios("");
                break;
            case "calificacion":
                evaluaciones.get(Integer.parseInt(res)).setCalificacion(0);
                break;
            case "criterios":
                evaluaciones.get(Integer.parseInt(res)).setCriterios(null);
                break;
            case "areaEvaluada":
                evaluaciones.get(Integer.parseInt(res)).setAreaEvaluada("");
                break;
        }            
        
    }
    
///////////////////////////CASOS DE USO////////////////////////////////////////    
    public void gestionarRecompensa(Empresa empresa, String idDepartamento
            , String idEmpleado){
        Departamento departamento = elegirDepartamento(empresa, idDepartamento);   
        Empleado empleado = buscarEmpleado(departamento, idEmpleado);
        this.verRecompensas(empleado);
        //Nota: Todas las condiciones son momentaneas, se cambian luego según
        //conveniencia para la vista
        if(1 == 1){            
            //Si se elige operar con una recompensa    
            String recompensa = this.indicarDatosRecompensa(empleado);
            if(1 == 1){
                //Si se elige agregar una recompensa
                while(!recompensa.equals(null)){
                    //Mientras el elemento indicado exista
                    recompensa = this.indicarDatosRecompensa(empleado);
                }
                empleado.getBeneficios().add(recompensa);
            }
            if(2 == 2){
                //Si se elige eliminar una recompensa
                while(recompensa.equals(null)){
                    //Mientras el elemento indicado no exista
                    recompensa = this.indicarDatosRecompensa(empleado);
                }
                empleado.getBeneficios().remove(recompensa);
            }
            this.verRecompensas(empleado);
        }
        else if(2 == 2){
            //Si se elige operar con un reconocimiento
            String reconocimiento = this.indicarDatosRecompensa(empleado);
            if(1 == 1){
                //Si se elige agregar un reconocimiento
                while(!reconocimiento.equals(null)){
                    //Mientras el elemento indicado exista
                    reconocimiento = this.indicarDatosRecompensa(empleado);
                }
                empleado.getReconocimientos().add(reconocimiento);
            }
            else if(1 == 1){
                //Si se elige eliminar un reconocimiento
                while(reconocimiento.equals(null)){
                    //Mientras el elemento indicado no exista
                    reconocimiento = this.indicarDatosRecompensa(empleado);
                }
                empleado.getReconocimientos().remove(reconocimiento);
            }  
            this.verRecompensas(empleado);
        }
        else{
            //Si se elige salir
        }
    }
    
    public void evaluarRendimiento(Empresa empresa, String idDepartamento
            , String idEmpleado){
        //Metodo que permite evaluar el rendimiento de un empleado
        Departamento departamento = elegirDepartamento(empresa, idDepartamento);   
        Empleado empleado = buscarEmpleado(departamento, idEmpleado);
        boolean tiene = tieneEvaluaciones(empleado);
        String res = null; //Asignar valor de respuesta
        if(tiene == false){            
            if(res.equals("Agregar")){
                //Se agrega una evaluacion a un empleado
                this.agregarEvaluacion(empleado);
            }
            else if(res.equals("Salir")){
                //Salir de evaluarRendimiento
            }
        }
        else if(tiene == true){
            //Se consulta una evaluacion de un empleado
            if(res.equals("Consultar")){
                this.consultarEvaluacion(empleado);
            }
            else if(res.equals("Modificar")){
                //Se modifica los datos de una evaluacion de un empleado
                this.modificarEvaluacion(empleado);
            }
        }
        
    }
    
    */
    private boolean tieneEvaluaciones(Empleado empleado){
        //Metodo para obtener una lista de evaluaciones que se le 
        //han hecho a un empleado
        ArrayList<Evaluacion> evaluaciones = null; //Asignar un valor conveniente
        ArrayList<Evaluacion> aux = null;
        if(evaluaciones.isEmpty())
            return false;
        else
            return true;
    }  
    
    public void consultarEvaluacion(Empleado empleado){
        //Metodo consultar una evaluacion según un empleado
        ArrayList<Evaluacion> evaluaciones = null; //Asginar valor
        for(Evaluacion evaluacion: evaluaciones){
            //Se muestran las evaluaciones            
        }
        String res = null; //Asginar valor de seleccion
        evaluaciones.get(Integer.parseInt(res));
    }
    
    public void agregarEvaluacion(Empleado empleado){
        //Metodo agregar una evaluacion a un empleado
        
        //Asignar valores a conveniencia
        String resultado = null, comentarios = null, areaEvaluada = null, 
                nombre = null, descripccion = null; 
        int calificacion = 0, id = 0; 
        String[] criterios = null; 
        boolean estado = true;
        LocalDateTime fecha = null;
        
        Evaluacion evaluacion = new Evaluacion(resultado, comentarios, calificacion, 
            criterios, areaEvaluada, id, nombre, 
            fecha, descripccion, estado);
        //Evaluacion.agregarEvaluacion //<-- falta este metodo en Evaluacion
    }
    
    public void modificarEvaluacion(Empleado empleado){
        //Metodo para modificar los datos de una evaluacion
        ArrayList<Evaluacion> evaluaciones = null; //Asginar valor
        for(Evaluacion evaluacion: evaluaciones){
            //Se muestran las evaluaciones            
        }
        String res = null; //Asginar valor de seleccion
        switch(res){
            case "resultado":
                evaluaciones.get(Integer.parseInt(res)).setResultado("");
                break;
            case "comentarios":
                evaluaciones.get(Integer.parseInt(res)).setComentarios("");
                break;
            case "calificacion":
                evaluaciones.get(Integer.parseInt(res)).setCalificacion(0);
                break;
            case "criterios":
                evaluaciones.get(Integer.parseInt(res)).setCriterios(null);
                break;
            case "areaEvaluada":
                evaluaciones.get(Integer.parseInt(res)).setAreaEvaluada("");
                break;
        }            
        
    }
    
///////////////////////////CASOS DE USO////////////////////////////////////////    
    public void gestionarRecompensa(Empresa empresa, String idDepartamento
            , String idEmpleado){
        Departamento departamento = elegirDepartamento(empresa, idDepartamento);   
        Empleado empleado = buscarEmpleado(departamento, idEmpleado);
        this.verRecompensas(empleado);
        //Nota: Todas las condiciones son momentaneas, se cambian luego según
        //conveniencia para la vista
        if(1 == 1){            
            //Si se elige operar con una recompensa    
            String recompensa = this.indicarDatosRecompensa(empleado);
            if(1 == 1){
                //Si se elige agregar una recompensa
                while(!recompensa.equals(null)){
                    //Mientras el elemento indicado exista
                    recompensa = this.indicarDatosRecompensa(empleado);
                }
                empleado.getBeneficios().add(recompensa);
            }
            if(2 == 2){
                //Si se elige eliminar una recompensa
                while(recompensa.equals(null)){
                    //Mientras el elemento indicado no exista
                    recompensa = this.indicarDatosRecompensa(empleado);
                }
                empleado.getBeneficios().remove(recompensa);
            }
            this.verRecompensas(empleado);
        }
        else if(2 == 2){
            //Si se elige operar con un reconocimiento
            String reconocimiento = this.indicarDatosRecompensa(empleado);
            if(1 == 1){
                //Si se elige agregar un reconocimiento
                while(!reconocimiento.equals(null)){
                    //Mientras el elemento indicado exista
                    reconocimiento = this.indicarDatosRecompensa(empleado);
                }
                empleado.getReconocimientos().add(reconocimiento);
            }
            else if(1 == 1){
                //Si se elige eliminar un reconocimiento
                while(reconocimiento.equals(null)){
                    //Mientras el elemento indicado no exista
                    reconocimiento = this.indicarDatosRecompensa(empleado);
                }
                empleado.getReconocimientos().remove(reconocimiento);
            }  
            this.verRecompensas(empleado);
        }
        else{
            //Si se elige salir
        }
    }
    
    public void evaluarRendimiento(Empresa empresa, String idDepartamento
            , String idEmpleado){
        //Metodo que permite evaluar el rendimiento de un empleado
        Departamento departamento = elegirDepartamento(empresa, idDepartamento);   
        Empleado empleado = buscarEmpleado(departamento, idEmpleado);
        boolean tiene = tieneEvaluaciones(empleado);
        String res = null; //Asignar valor de respuesta
        if(tiene == false){            
            if(res.equals("Agregar")){
                //Se agrega una evaluacion a un empleado
                this.agregarEvaluacion(empleado);
            }
            else if(res.equals("Salir")){
                //Salir de evaluarRendimiento
            }
        }
        else if(tiene == true){
            //Se consulta una evaluacion de un empleado
            if(res.equals("Consultar")){
                this.consultarEvaluacion(empleado);
            }
            else if(res.equals("Modificar")){
                //Se modifica los datos de una evaluacion de un empleado
                this.modificarEvaluacion(empleado);
            }
        }
        
    }
        
    public Empleado planificarSucesion(Departamento departamento, String idEmpleado) {
        // Método para planificar la sucesión
        Empleado empleado = buscarEmpleado(departamento, idEmpleado);
        String plan = null; //Agregar valor a conveniencia
        //departamento.agregarPlanSucesion(plan); //Habria que validar el plan de sucesion en Departamento
        
        //empleado.mostrarDatos(); //Se muestran los datos del empleado
        
        if (empleado != null) {
            return empleado;
        } else {
            return null; //No hay empleado para sucesión
        }
    }

    public void asignarTarea(Departamento departamento, String idEmpleado, String tipo){
        //Método para asignar una tarea para planificar la formación y desarrollo de un empleado
        
        if(tipo.equals("evaluación de formación") || tipo.equals("evaluacion de formacion")){
            //Evaluacion evaluacion = new Evaluacion();
        }
    }
    
}
