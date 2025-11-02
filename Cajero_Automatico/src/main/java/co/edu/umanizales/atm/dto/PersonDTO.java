package co.edu.umanizales.atm.dto;

/**
 * Data Transfer Object for Person entity.
 * Used to transfer person data between layers.
 */
public class PersonDTO {
    private String name;
    private int age;

    /**
     * Default constructor.
     */
    public PersonDTO() {
    }

    /**
     * Constructs a new PersonDTO with the specified name and age.
     *
     * @param name the name of the person
     * @param age the age of the person
     */
    public PersonDTO(String name, int age) {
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
}
