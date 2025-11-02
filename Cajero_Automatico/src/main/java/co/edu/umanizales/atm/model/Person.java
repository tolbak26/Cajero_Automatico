package co.edu.umanizales.atm.model;

/**
 * Represents a person with basic information.
 * Demonstrates encapsulation, classes, objects, and constructors.
 */
public class Person {
    private String name;
    private int age;

    /**
     * Constructs a new Person with the specified name and age.
     *
     * @param name the name of the person
     * @param age the age of the person
     */
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * Gets the name of the person.
     *
     * @return the person's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the person.
     *
     * @param name the new name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the age of the person.
     *
     * @return the person's age
     */
    public int getAge() {
        return age;
    }

    /**
     * Sets the age of the person.
     *
     * @param age the new age to set
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * Displays a generic greeting.
     */
    public void greet() {
        System.out.println("Hello!");
    }

    /**
     * Displays a personalized greeting.
     *
     * @param message the message to include in the greeting
     */
    public void greet(String message) {
        System.out.println("Hello, " + message);
    }

    /**
     * Returns a string representation of the person.
     *
     * @return a string containing the person's name
     */
    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
