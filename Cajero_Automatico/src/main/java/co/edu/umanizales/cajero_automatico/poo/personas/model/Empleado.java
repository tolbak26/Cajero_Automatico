package co.edu.umanizales.cajero_automatico.poo.personas.model;

// 6. Herencia y 7. Polimorfismo
public class Empleado extends Persona implements Trabajador {
    private double salario;

    public Empleado(String nombre, int edad, double salario) {
        super(nombre, edad);
        this.salario = salario;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public String presentarse() {
        return "Soy un empleado y gano " + salario;
    }

    @Override
    public void trabajar() {
        System.out.println(getNombre() + " está trabajando");
    }
}
