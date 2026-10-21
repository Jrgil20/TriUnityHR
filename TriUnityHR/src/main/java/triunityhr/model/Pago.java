package triunityhr.model;

import java.io.FileWriter;
import java.io.IOException;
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

    // Métodos

    // Método para generar el comprobante/recibo del pago
    public void generarRecibo(Empleado e) {
        if (e == null) {
            throw new IllegalArgumentException("El empleado no puede ser nulo");
        }

        StringBuilder recibo = new StringBuilder();
        recibo.append("=========================================\n");
        recibo.append("            RECIBO DE PAGO               \n");
        recibo.append("=========================================\n");
        recibo.append("ID de Pago: ").append(idDepago).append("\n");
        recibo.append("Fecha de Pago: ").append(fechaDePago != null ? fechaDePago.toString() : "N/A").append("\n");
        recibo.append("Fecha de Procesamiento: ").append(fechaDeProcesamiento != null ? fechaDeProcesamiento.toString() : "N/A").append("\n");
        recibo.append("Estatus: ").append(estatusDelPago).append("\n");
        recibo.append("-----------------------------------------\n");
        recibo.append("DATOS DEL EMPLEADO:\n");
        recibo.append("Nombre: ").append(e.getNombre()).append("\n");
        recibo.append("Cédula / Identificación: ").append(e.getIdentificacion()).append("\n");
        recibo.append("Departamento: ").append(e.getDepartamento()).append("\n");
        recibo.append("Puesto: ").append(e.getPuesto()).append("\n");
        recibo.append("-----------------------------------------\n");
        recibo.append("DETALLES DEL PAGO:\n");
        recibo.append("Monto: $").append(String.format("%.2f", montoDePago)).append("\n");
        recibo.append("Tipo de Pago: ").append(tipoDePago).append("\n");
        recibo.append("Detalles: ").append(detallesDelPago).append("\n");
        recibo.append("=========================================\n");

        String reciboStr = recibo.toString();
        System.out.println(reciboStr);

        String fileName = "recibo_pago_" + idDepago + ".txt";
        try (FileWriter fileWriter = new FileWriter(fileName)) {
            fileWriter.write(reciboStr);
        } catch (IOException ex) {
            System.err.println("Error al guardar el archivo de recibo: " + ex.getMessage());
        }
    }
}
