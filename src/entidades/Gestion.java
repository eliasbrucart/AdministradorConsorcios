package entidades;

public class Gestion {
    private int id;
    private int idEdificio;
    private float entradas;
    private float salidas;
    private float expensasOrdinarias;
    private float expensasExtraordinarias;
    private float sueldoEmpleado;
    private float gastosMantenimiento;
    private float liquidacionExpensas;
    public Gestion(){

    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setIdEdificio(int idEdificio){
        this.idEdificio = idEdificio;
    }

    public int getIdEdificio(){
        return this.idEdificio;
    }

    public void setEntradas(float entradas) {
        this.entradas = entradas;
    }

    public float getEntradas() {
        return entradas;
    }

    public void setSalidas(float salidas) {
        this.salidas = salidas;
    }

    public float getSalidas() {
        return salidas;
    }

    public void setExpensasOrdinarias(float expensasOrdinarias) {
        this.expensasOrdinarias = expensasOrdinarias;
    }

    public float getExpensasOrdinarias() {
        return expensasOrdinarias;
    }

    public void setExpensasExtraordinarias(float expensasExtraordinarias) {
        this.expensasExtraordinarias = expensasExtraordinarias;
    }

    public float getExpensasExtraordinarias() {
        return expensasExtraordinarias;
    }

    public void setSueldoEmpleado(float sueldoEmpleado) {
        this.sueldoEmpleado = sueldoEmpleado;
    }

    public float getSueldoEmpleado() {
        return sueldoEmpleado;
    }

    public void setGastosMantenimiento(float gastosMantenimiento) {
        this.gastosMantenimiento = gastosMantenimiento;
    }

    public float getGastosMantenimiento() {
        return gastosMantenimiento;
    }

    public void setLiquidacionExpensas(float liquidacionExpensas) {
        this.liquidacionExpensas = liquidacionExpensas;
    }

    public float getLiquidacionExpensas() {
        return liquidacionExpensas;
    }
}
