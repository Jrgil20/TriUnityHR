package triunityhr.model;

import java.util.Date;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.Duration;

public class Contrato {
    // Atributos
    private String idContrato;
    private String tipoContrato;
    private Date fechaDeInicio;
    private Date fechaFinal;
    private Salario salario;
    private int tiempoLibre;

    private HorarioLaboral horario;

    // Constructor
    public Contrato(String idContrato, 
            String tipoContrato, Date fechaDeInicio, Date fechaFinal, 
            Salario salario, int tiempoLibre, HorarioLaboral horario) {

        this.idContrato = idContrato;
        this.tipoContrato = tipoContrato;
        this.fechaDeInicio = fechaDeInicio;
        this.fechaFinal = fechaFinal;
        this.salario = salario;
        this.tiempoLibre = tiempoLibre;
        this.horario = horario;
    }

    // Getters y Setters
    public String getIdContrato() {
        return idContrato;
    }

    public void setIdContrato(String idContrato) {
        this.idContrato = idContrato;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(String tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    public Date getFechaDeInicio() {
        return fechaDeInicio;
    }

    public void setFechaDeInicio(Date fechaDeInicio) {
        this.fechaDeInicio = fechaDeInicio;
    }

    public Date getFechaFinal() {
        return fechaFinal;
    }

    public void setFechaFinal(Date fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    public Salario getSalario() {
        return salario;
    }

    public void setSalario(Salario salario) {
        this.salario = salario;
    }

    public int getTiempoLibre() {
        return tiempoLibre;
    }

    public void setTiempoLibre(int tiempoLibre) {
        this.tiempoLibre = tiempoLibre;
    }

    public HorarioLaboral getHorarioLaboral() {
        return horario;
    }

    public void setHorarioLaboral(HorarioLaboral horario) {
        this.horario = horario;

    }
    
    // Métodos

    //Método para calcular el tiempo de antiguedad según el contrato
    public long calcularTiempoAntiguedad(Date fechaInicio) {
        LocalDateTime fechaActual = LocalDateTime.now();
        LocalDateTime fechaInicioLocal = fechaInicio.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        Duration duracion = Duration.between(fechaInicioLocal, fechaActual);
        return duracion.toDays();
    }

}

