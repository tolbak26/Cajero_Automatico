package co.edu.umanizales.people.model;

// Encapsulation, Classes, Objects, Constructors
public class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    // Method overloading
    public void greet() {
        System.out.println("Hello!");
    }

    public void greet(String message) {
        System.out.println("Hello, " + message);
    }

    // Overriding (see subclass)
    public String introduce() {
        return "I am a person named " + name;
    }
}
