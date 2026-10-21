package triunityhr.model;

public class Deduccion {
    // Atributos
    private String nombre;
    private String tipo;
    private int porcentaje;
    private double montoFijo;

    // Constructor
    public Deduccion(String nombre, String tipo, int porcentaje, double montoFijo) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.porcentaje = porcentaje;
        this.montoFijo = montoFijo;
    }

    // Constructor sin porcentaje
    public Deduccion(String nombre, String tipo, double montoFijo) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.porcentaje = 0;
        this.montoFijo = montoFijo;
    }

    // Constructor sin monto fijo
    public Deduccion(String nombre, String tipo, int porcentaje) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.porcentaje = porcentaje;
        this.montoFijo = 0;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public int getPorcentaje() {
        return porcentaje;
    }

    public double getMontoFijo() {
        return montoFijo;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setPorcentaje(int porcentaje) {
        this.porcentaje = porcentaje;
    }

    public void setMontoFijo(double montoFijo) {
        this.montoFijo = montoFijo;
    }

    // Métodos

    // Método para calcular el valor total de la deducción
    public double calcularValorTotal(double deducible) {
        double valorTotal = montoFijo + (deducible * porcentaje / 100);
        return valorTotal;
    }

    // Método para generar el formulario de deducción
    public Formulario generarFormulario(int id) {
        String desc = "Formulario de deducción para " + this.nombre + " (" + this.tipo + "). Monto fijo: " + this.montoFijo + ", Porcentaje: " + this.porcentaje + "%.";
        return new Formulario(id, "Formulario " + this.nombre, java.time.LocalDateTime.now(), desc, false);
    }

    public Formulario generarFormulario(int id, String descripcion) {
        String desc = descripcion != null && !descripcion.trim().isEmpty() ? descripcion : "Formulario de deducción: " + this.nombre;
        return new Formulario(id, "Formulario " + this.nombre, java.time.LocalDateTime.now(), desc, false);
    }
}
