package triunityhr.model;

public class Salario {
    // Atributos
    private String periodoDePago = "quincenal";
    private double salarioBase;
    private double salarioNeto;
    private Set<Bono> bonos;
    private Set<Deduccion> deducciones;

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

    public List<Bono> getBonos() {
        return new ArrayList<>(bonos);
    }

    public void setBonos(List<Bono> bonos) {
        this.bonos = new HashSet<>(bonos);
    }

    public List<Deduccion> getDeducciones() {
        return new ArrayList<>(deducciones);
    }

    public void setDeducciones(List<Deduccion> deducciones) {
        this.deducciones = new HashSet<>(deducciones);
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
                totalDeducciones += deduccion.getMonto();
        }
        return totalDeducciones;
    }
    
    public double totalDeducciones() {
        double totalDeducciones = 0;
        for (Deduccion deduccion : deducciones) {
            totalDeducciones += deduccion.getMonto();
        }
        return totalDeducciones;
    }

    public double calcularSalariobruto() {
        double totalBonos = totalBonos();
        double salarioNeto = salarioBase + totalBonos;
        return salarioBruto;
    }

    public double calcularSalarioNeto() {
        double bruto = calcularSalariobruto();
        double totalDeducciones = totalDeducciones();
        double salarioNeto = bruto - totalDeducciones;
        return salarioNeto;
    }
}