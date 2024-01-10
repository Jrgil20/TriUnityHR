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
}
