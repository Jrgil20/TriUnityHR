package triunityhr.model;

import java.util.Date;

public class PlanDeContratacion {
    
    // Atributos
    private Date periodo;
    private String[] vacantes;
    private String[] contratacionRequerida;
    private Gerente responsable;
    
    // Constructor
    public PlanDeContratacion(Date periodo, String[] vacantes, 
            String[] contratacionRequerida, Gerente responsable) {
        this.periodo = periodo;
        this.vacantes = vacantes;
        this.contratacionRequerida = contratacionRequerida;
        this.responsable = responsable;
    }

    // Getters y Setters
    public Date getPeriodo() {
        return periodo;
    }

    public void setPeriodo(Date periodo) {
        this.periodo = periodo;
    }

    public String[] getVacantes() {
        return vacantes;
    }

    public void setVacantes(String[] vacantes) {
        this.vacantes = vacantes;
    }

    public String[] getContratacionRequerida() {
        return contratacionRequerida;
    }

    public void setContratacionRequerida(String[] contratacionRequerida) {
        this.contratacionRequerida = contratacionRequerida;
    }

    public Gerente getResponsable() {
        return responsable;
    }

    public void setResponsable(Gerente responsable) {
        this.responsable = responsable;
    }
}

