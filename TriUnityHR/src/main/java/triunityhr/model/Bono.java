package triunityhr.model;

public class Bono {
    // Atributos
    private String nombre;
    private double monto;
    private String fechaDeEntrega;
    private boolean recurrente;

    // Constructores
    public Bono(String nombre, double monto, String fechaDeEntrega, boolean recurrente) {
        this.nombre = nombre;
        this.monto = monto;
        this.fechaDeEntrega = fechaDeEntrega;
        this.recurrente = recurrente;
    }
    
    public Bono(String nombre, double monto, String fechaDeEntrega) {
        this.nombre = nombre;
        this.monto = monto;
        this.fechaDeEntrega = fechaDeEntrega;
        this.recurrente = false;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getFechaDeEntrega() {
        return fechaDeEntrega;
    }

    public void setFechaDeEntrega(String fechaDeEntrega) {
        this.fechaDeEntrega = fechaDeEntrega;
    }

    public boolean isRecurrente() {
        return recurrente;
    }

    public void setRecurrente(boolean recurrente) {
        this.recurrente = recurrente;
    }
}
