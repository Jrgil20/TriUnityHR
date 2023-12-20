package triunityhr.model;

import java.util.HashSet;
import java.util.Set;

public class Salario {

    // Atributos
    private String periodoDePago = "quincenal";
    private double salarioBase;
    private double salarioNeto;
    private Set<Bono> bonos;
    private Set<Deduccion> deducciones;

    // Constructor
    public salario(String periodoDePago, double salarioBase) {
        this.periodoDePago = periodoDePago;
        this.salarioBase = salarioBase;
        this.bonos = new HashSet<>();
        this.deducciones = new HashSet<>();
    }

    public Salario(double salarioBase) {
        this.salarioBase = salarioBase;
        this.bonos = new HashSet<>();
        this.deducciones = new HashSet<>();
    }

    // Getters y setters
    public String getPeriodoDePago() {
        return periodoDePago;
    }

    public void setPeriodoDePago(String periodoDePago) {
        this.periodoDePago = periodoDePago;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public double getSalarioNeto() {
        return salarioNeto;
    }

    public void setSalarioNeto(double salarioNeto) {
        this.salarioNeto = salarioNeto;
    }

    public Set<Bono> getBonos() {
        return bonos;
    }

    public void setBonos(Set<Bono> bonos) {
        this.bonos = bonos;
    }

    public Set<Deduccion> getDeducciones() {
        return deducciones;
    }

    public void setDeducciones(Set<Deduccion> deducciones) {
        this.deducciones = deducciones;
    }

    // Metodos

    // Método para agregar un bono
    public void agregarBono(Bono bono) {
        bonos.add(bono);
    }

    // Método para eliminar un bono
    public void eliminarBono(Bono bono) {
        bonos.remove(bono);
    }

    // Método para agregar una deducción
    public void agregarDeduccion(Deduccion deduccion) {
        deducciones.add(deduccion);
    }

    // Método para eliminar una deducción
    public void eliminarDeduccion(Deduccion deduccion) {
        deducciones.remove(deduccion);
    }

    // Método para calcular el total de bonos
    public double totalBonos() {
        double totalBonos = 0;
        for (Bono bono : bonos) {
            totalBonos += bono.getMonto();
        }
        return totalBonos;
    }

    // Método para calcular el total de impuestos (deducciones de tipo impuesto)
    public double totalImpuestos() {
        double totalDeducciones = 0;
        for (Deduccion deduccion : deducciones) {
            if (deduccion.getTipo().equals("impuesto"))
                totalDeducciones += deduccion.getMontoFijo();
        }
        return totalDeducciones;
    }

    // Método para calcular el total de deducciones (de cualquier tipo)
    public double totalDeducciones() {
        double totalDeducciones = 0;
        for (Deduccion deduccion : deducciones) {
            totalDeducciones += deduccion.getMontoFijo();
        }
        return totalDeducciones;
    }

    // Método para calcular el salario bruto
    public double calcularSalariobruto() {
        double totalBonos = totalBonos();
        double salarioBruto = salarioBase + totalBonos;
        return salarioBruto;
    }

    // Método para calcular el salario neto (la diferencia del
    // salario bruto y las deducciones totales)
    public double calcularSalarioNeto() {
        double bruto = calcularSalariobruto();
        double totalDeducciones = totalDeducciones();
        return bruto - totalDeducciones;
    }
}
