package triunityhr.model;

import java.util.Set;

public class Salario {
    // Atributos
    private String periodoDePago = "quincenal";
    private double salarioBase;
    private double salarioNeto;
    private Set<Bono> bonos;
    private Set<Deduccion> deducciones;

    // Constructor
    public Salario(double salarioBase, Set<Bono> bonos, Set<Deduccion> deducciones) {
        this.salarioBase = salarioBase;
        this.bonos = bonos;
        this.deducciones = deducciones;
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
    public void agregarBono(Bono bono) {
        bonos.add(bono);
    }
    public void eliminarBono(Bono bono) {
        bonos.remove(bono);
    }
    public void agregarDeduccion(Deduccion deduccion) {
        deducciones.add(deduccion);
    }
    public void eliminarDeduccion(Deduccion deduccion) {
        deducciones.remove(deduccion);
    }
    public double totalBonos() {
        double totalBonos = 0;
        for (Bono bono : bonos) {
            totalBonos += bono.getMonto();
        }
        return totalBonos;
    }

    public double totalImpuestos() {
        double totalDeducciones = 0;
        for (Deduccion deduccion : deducciones) {
            if (deduccion.getTipo().equals("impuesto"))
                totalDeducciones += deduccion.getMontoFijo();
        }
        return totalDeducciones;
    }
    
    public double totalDeducciones() {
        double totalDeducciones = 0;
        for (Deduccion deduccion : deducciones) {
            totalDeducciones += deduccion.getMontoFijo();
        }
        return totalDeducciones;
    }

    public double calcularSalariobruto() {
        double totalBonos = totalBonos();
        double salarioBruto= salarioBase + totalBonos;
        return salarioBruto;
    }

    public double calcularSalarioNeto() {
        double bruto = calcularSalariobruto();
        double totalDeducciones = totalDeducciones();
        double salarioNeto = bruto - totalDeducciones;
        return salarioNeto;
    }
}