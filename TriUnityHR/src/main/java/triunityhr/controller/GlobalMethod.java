package triunityhr.controller;

import java.util.ArrayList;
import java.util.Random;
import java.util.Set;

import triunityhr.model.Bono;
import triunityhr.model.Contrato;
import triunityhr.model.Empleado;
import triunityhr.model.HorarioLaboral;

public class GlobalMethod {

    public static String IDGenerator(int length) {
        // Método para generar un id aleatorio
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder(length);
        Random random = new Random();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());
            char randomChar = characters.charAt(index);
            sb.append(randomChar);
        }

        return sb.toString();
    }

    public int totalEmpleados(Set<Empleado> listaEmpleados) {
        // Método para calcular el total de empleados dado set de Empleado
        int cont = 0;
        for (Empleado empleado : listaEmpleados) {
            cont++;
        }
        return cont;
    }

    public double calcularPorcentajeDeSatisfaccion(Set<Empleado> listaEmpleados) {
        // Método para calcular el porcentaje de satisfación dado un set de Empleado
        double acumBonos = 0, nEmpleadosConBono = 0;
        for (Empleado empleado : listaEmpleados) {
            double nBonos = 0;
            if (!empleado.getBeneficios().isEmpty()) {
                nEmpleadosConBono++;
                for (String bonos : empleado.getBeneficios()) {
                    nBonos++;
                }
            }
            acumBonos += nBonos;
        }
        double promedioBonos = acumBonos / nEmpleadosConBono;
        return promedioBonos;
    }

}