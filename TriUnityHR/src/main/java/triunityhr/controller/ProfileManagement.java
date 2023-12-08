package triunityhr.controller;

import java.util.ArrayList;

import triunityhr.model.Departamento;
import triunityhr.model.Empleado;
import triunityhr.model.Empresa;
import triunityhr.model.Solicitud;

public class ProfileManagement implements Employee{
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

    public void mostrarDatosSolicitud(Solicitud solicitud){
        //Metodo para mostrar los datos de una solicitud
        //Boceto para luego pasarlo a la vista
        System.out.println("Id: " + solicitud.getId());
        System.out.println("Tipo: " + solicitud.getTipo());
        System.out.println("Fecha: " + solicitud.getFecha());        
        System.out.println("Motivo: " + solicitud.getMotivo());
    }

/////////////////////////////////CASOS DE USO///////////////////////////////////

    public void consultarSolicitudesTiempoLibre(ArrayList<Solicitud> solicitudes){
        //Metodo para consultar las solicitudes de tiempo libre
        for(Solicitud solicitud: solicitudes){
            this.mostrarDatosSolicitud(solicitud);
            String res = null; //Asignar valor del estado a asignar a la solicitud
            String motivo = null; //Asignar motivo de la solicitud
            solicitud.marcarEstado(res, motivo);                            
        }
    }

}
