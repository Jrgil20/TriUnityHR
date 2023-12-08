package triunityhr.controller;

import java.sql.Date;
import java.sql.Time;
import java.time.LocalDateTime;
import java.util.ArrayList;

import triunityhr.model.Departamento;
import triunityhr.model.Empleado;
import triunityhr.model.Empresa;
import triunityhr.model.Encuesta;
import triunityhr.model.Evento;

public class EmployeeExpManagement implements Employee{
    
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

    public void mostrarDatosEvento(Evento evento, ArrayList<Empleado> invitados){
        //Metodo para mostrar los datos de un evento
        //Boceto para luego pasarlo a la vista        
        System.out.println("Nombre: " + evento.getNombre());
        System.out.println("Hora de inicio: " + evento.getHoraInicio());
        System.out.println("Hora de cierre: " + evento.getHoraCierre());
        System.out.println("Encargado: " + evento.getEncargado());
        System.out.println("Fecha: " + evento.getFecha());
        System.out.println("Lugar: " + evento.getLugar());
        System.out.println("Invitados:\n");
        for(Empleado invitado : invitados){            
            System.out.println("Invitado: " + invitado.getNombre());
        }        
    }    

    public Encuesta elegirEncuesta(ArrayList<Encuesta> encuestas){        
        for(Encuesta encuesta : encuestas){
            if(encuesta.isEstado())
                encuesta.getNombre(); //Se muestra la encuesta cuyo estado sea true            
        }
        int opcion = 0; //Opcion elegida por el usuario
        return encuestas.get(opcion); //Se retorna la encuesta elegida
    }

    public void mostrarEncuestasPendientes(ArrayList<Encuesta> encuestas){
        //Metodo para mostrar las encuestas disponibles
        //Boceto para luego pasarlo a la vista
        for(Encuesta encuesta : encuestas){
            if(encuesta.isEstado())
                encuesta.getNombre(); //Se muestra la encuesta cuyo estado sea true            
        }
    }

//////////////////////////////CASOS DE USO///////////////////////////////////////

    public void planificarEvento(){
        //Metodo para planificar un evento

        //Asignar valores convenientes
        String nombre = null;
        Time horaInicio = null;
        Time horaCierre = null;
        Empleado encargado = null;
        Date fecha = null;
        String lugar = null;
        boolean parada = true;
        Departamento departamento = null;
        String idEmpleado = null;

        Evento evento = new Evento(nombre, horaInicio, horaCierre,encargado, fecha, lugar);
        //falta un metodo para agregar invitados al evento en la clase Evento
        
        ArrayList<Empleado> invitados = null; //Asignar valores convenientes

        while (parada) {
            Empleado empleado = buscarEmpleado(departamento, idEmpleado);
            if(!invitados.contains(empleado)){
                invitados.add(empleado);
            }
            String res = null; //Condicion para parar el ciclo
            if(res.equals("no")){
                parada = false;
            }
        }
        
        mostrarDatosEvento(evento, invitados);
    }

    public void crearEncuesta(Empresa empresa, String idDepartamento){
        //Metodo para crear una encuesta para recoger el feedback de los empleados
        
        Departamento departamento = elegirDepartamento(empresa, idDepartamento);
        //Asignar valores convenientes
        int id = 0;
        String nombre = null;
        LocalDateTime fecha = null;
        String descripcion = null;
        boolean estado = false;
        ArrayList<String> preguntas = null;
        ArrayList<String> respuestas = null;
        boolean parada = true;
        Encuesta encuesta = new Encuesta(id, nombre, fecha, descripcion, estado, preguntas, respuestas, departamento);

        while(parada){
            String pregunta = null; //Asignar valores convenientes
            encuesta.agregarPregunta(pregunta);
            String res = null; //Condicion para parar el ciclo
            if(res.equals("no")){
                parada = false;
            }
        }

        //Falta un atributo en Departamento para agregar la encuesta, junto con su respectivo metodo setter
        //departamento.agregarEncuesta(encuesta);
        
        //Se muestra que el departamento elegido ha recibido la encuesta
        //logica adicional para mostrar la encuesta en la vista        
    }

    public void verEncuestas(Empresa empresa, String idDepartamento){
        //Metodo para ver las encuestas disponibles

        Departamento departamento = elegirDepartamento(empresa,idDepartamento);

        //falta el atributo en Departamento para almacenar las encuestas
        ArrayList<Encuesta> encuestas = null; //Asignar valores convenientes

        if(encuestas.isEmpty()){
            //logica adicional para mostrar que no hay encuestas disponibles
        }else{
            String res = null; //Condicion para saber si el usuario desea responder una encuesta
            if(res.equals("responder")){
                Encuesta encuesta = this.elegirEncuesta(encuestas); //Se elige una encuesta

                for(Empleado empleado: departamento.getListaEmpleados()){ //Cada empleado del departamento responde la encuesta
                    //Nota: haría falta un atributo en Empleado para almacenar las respuestas correspondientes
                    
                    for(int i = 0; i < encuesta.getPreguntas().size(); i++){
                        encuesta.getPreguntas().get(i); //Se muestra la pregunta
                        //logica adicional para mostrar las preguntas de la encuesta

                        String respuesta = null; //Asignar valores convenientes
                        encuesta.agregarRespuesta(respuesta);
                    }
                }                
                encuesta.setEstado(false); //Se cambia el estado de la encuesta a false
                this.mostrarEncuestasPendientes(encuestas); //Se muestran las encuestas disponibles
            }
            else if(res.equals("salir")){
                this.mostrarEncuestasPendientes(encuestas); //Se muestran las encuestas disponibles
            }
        }
    }

}
