package co.edu.umanizales.people.model;

// Inheritance & Polymorphism
public class Employee extends Person implements Worker {
    private double salary;

    public Employee(String name, int age, double salary) {
        super(name, age);
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String introduce() {
        return "I am an employee and I earn " + salary;
    }

    @Override
    public void work() {
        System.out.println(getName() + " is working");
    }
}
