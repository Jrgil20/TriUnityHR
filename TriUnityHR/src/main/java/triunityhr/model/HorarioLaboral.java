package triunityhr.model;

import java.sql.Time;

public class HorarioLaboral {
    // Atributos
    private Time inicio;
    private Time fin;
    private Time entrada;
    private Time salida;
    private int horasExtra;
    
    // Constructor
    public HorarioLaboral(Time inicio, Time fin, Time entrada, 
            Time salida, int horasExtra) {
        this.inicio = inicio;
        this.fin = fin;
        this.entrada = entrada;
        this.salida = salida;
        this.horasExtra = horasExtra;
    }

    // Getters y Setters
    public Time getInicio() {
        return inicio;
    }

    public void setInicio(Time inicio) {
        this.inicio = inicio;
    }

    public Time getFin() {
        return fin;
    }

    public void setFin(Time fin) {
        this.fin = fin;
    }

    public Time getEntrada() {
        return entrada;
    }

    public void setEntrada(Time entrada) {
        this.entrada = entrada;
    }

    public Time getSalida() {
        return salida;
    }

    public void setSalida(Time salida) {
        this.salida = salida;
    }

    public int getHorasExtra() {
        return horasExtra;
    }

    public void setHorasExtra(int horasExtra) {
        this.horasExtra = horasExtra;
    }
        
    // Métodos
    
    //Método para registrar horas extra en el horario laboral
    public void RegistrarHorasExtra() {
        long diferenciaEntradaSalida = salida.getTime() - entrada.getTime();
        
        int minutosTrabajados = (int) (diferenciaEntradaSalida / 1000 / 60);
        int minutosACumplir = (int) ((fin.getTime() - inicio.getTime()) / 1000 / 60);
        
        int horasTrabajadas = minutosTrabajados / 60;
        int horasACumplir = minutosACumplir / 60;
         int horasAdicionales;
        if (horasTrabajadas > horasACumplir) {
            horasAdicionales= horasTrabajadas - horasACumplir;
        } else {
            horasAdicionales=0;
        }
        horasExtra = horasExtra + horasAdicionales;
    }

    //Método para calcular el cumplimiento del horario laboral
    public Boolean calcularCumplimiento() {
        long diferenciaInicioFin = fin.getTime() - inicio.getTime();
        long diferenciaEntradaSalida = salida.getTime() - entrada.getTime();
        
        int cumplimiento = (int) ((diferenciaEntradaSalida - diferenciaInicioFin) / 1000 / 60);
        if (cumplimiento > 0) {
            return true;    
        }else{
            return false;
        } 
    }

}
