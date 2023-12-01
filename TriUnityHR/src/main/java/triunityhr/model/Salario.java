package triunityhr.model;

public class Salario {
    // Atributos
    private String periodoDePago = "quincenal";
    private double salarioBase;
    private double salarioNeto;
    private Bono[] bonos;
    private Deduccion[] deducciones;

    // Constructor
    public Salario(double salarioBase, Bono[] bonos, Deduccion[] deducciones) {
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

    public Bono[] getBonos() {
        return bonos;
    }

    public void setBonos(Bono[] bonos) {
        this.bonos = bonos;
    }

    public Deduccion[] getDeducciones() {
        return deducciones;
    }

    public void setDeducciones(Deduccion[] deducciones) {
        this.deducciones = deducciones;
    }

    
}