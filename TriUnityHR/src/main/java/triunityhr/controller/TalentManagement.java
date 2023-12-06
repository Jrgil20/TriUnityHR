package triunityhr.controller;

import java.sql.Date;
import java.sql.Time;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import triunityhr.model.Empresa;
import triunityhr.model.Contrato;
import triunityhr.model.Deduccion;
import triunityhr.model.Departamento;
import triunityhr.model.Empleado;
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
    
    private void mostrarRecompensasYReconocimientos(Empleado empleado){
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
    
    public void reconocimientoYRecompensas(Empresa empresa, String idDepartamento
            , String idEmpleado){
        Departamento departamento = elegirDepartamento(empresa, idDepartamento);   
        Empleado empleado = buscarEmpleado(departamento, idEmpleado);
        this.mostrarRecompensasYReconocimientos(empleado);
        String recompensaOReconocimiento = null; //Asignar el valor correspondiente
        
        //Nota: Todas las condiciones son momentaneas, se cambian luego según
        //conveniencia para la vista
        if(1 == 1){
            //Si se elige agregar una recompensa/reconocimiento          
            
            if(1 == 1){
                //Si se elige agregar una recompensa
                empleado.getBeneficios().add(recompensaOReconocimiento);
            }
            else if(1 == 1){
                //Si se elige agregar un reconocimiento
                empleado.getReconocimientos().add(recompensaOReconocimiento);
            }
        }
        else if(2 == 2){
            //Si se elige eliminar una recompensa/reconocimiento
            
            this.mostrarRecompensasYReconocimientos(empleado);
            if(1 == 1){
                //Si se elige eliminar una recompensa
                empleado.getBeneficios().remove(recompensaOReconocimiento);
            }
            else if(1 == 1){
                //Si se elige eliminar un reconocimiento
                empleado.getReconocimientos().remove(recompensaOReconocimiento);
            }
        }
    }
    
    
    
}