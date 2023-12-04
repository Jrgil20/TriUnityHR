package triunityhr.controller;

import triunityhr.model.Empleado;
import triunityhr.model.Departamento;


public interface Employee {
    
    default Empleado buscarEmpleado(Departamento departamento, String idEmpleado) {
        for (Empleado empleado : departamento.getListaEmpleados()) {
            // Aquí puedes realizar alguna operación con cada empleado
            if (empleado.getIDdeEmpleado().equals(idEmpleado)) {
                return empleado;
            }
        }
        return null; // Si no se encuentra ningún empleado con el id proporcionado
    }

    //public Empleado buscarEmpleadoPorCedula(int cedula) {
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
       // return null; // Retornar null si no se encuentra el empleado}
}
