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
}
