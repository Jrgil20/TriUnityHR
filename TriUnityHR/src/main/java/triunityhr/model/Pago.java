package triunityhr.model;

import java.util.Date;

public class Pago {
    // Atributos
    private int idDepago;
    private Date fechaDePago;
    private double montoDePago;
    private String tipoDePago;
    private String detallesDelPago;
    private String estatusDelPago;
    private Date fechaDeProcesamiento;

    // Constructor
    public Pago(int idDepago, Date fechaDePago, double montoDePago,
            String tipoDePago, String detallesDelPago, String estatusDelPago,
            Date fechaDeProcesamiento) {

        this.idDepago = idDepago;
        this.fechaDePago = fechaDePago;
        this.montoDePago = montoDePago;
        this.tipoDePago = tipoDePago;
        this.detallesDelPago = detallesDelPago;
        this.estatusDelPago = estatusDelPago;
        this.fechaDeProcesamiento = fechaDeProcesamiento;
    }

    // Getters y Setters
    public int getIdDepago() {
        return idDepago;
    }

    public void setIdDepago(int idDepago) {
        this.idDepago = idDepago;
    }

    public Date getFechaDePago() {
        return fechaDePago;
    }

    public void setFechaDePago(Date fechaDePago) {
        this.fechaDePago = fechaDePago;
    }

    public double getMontoDePago() {
        return montoDePago;
    }

    public void setMontoDePago(double montoDePago) {
        this.montoDePago = montoDePago;
    }

    public String getTipoDePago() {
        return tipoDePago;
    }

    public void setTipoDePago(String tipoDePago) {
        this.tipoDePago = tipoDePago;
    }

    public String getDetallesDelPago() {
        return detallesDelPago;
    }

    public void setDetallesDelPago(String detallesDelPago) {
        this.detallesDelPago = detallesDelPago;
    }

    public String getEstatusDelPago() {
        return estatusDelPago;
    }

    public void setEstatusDelPago(String estatusDelPago) {
        this.estatusDelPago = estatusDelPago;
    }

    public Date getFechaDeProcesamiento() {
        return fechaDeProcesamiento;
    }

    public void setFechaDeProcesamiento(Date fechaDeProcesamiento) {
        this.fechaDeProcesamiento = fechaDeProcesamiento;
    }

    // Metodos

}
