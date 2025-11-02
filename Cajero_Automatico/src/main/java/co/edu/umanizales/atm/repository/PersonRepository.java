package co.edu.umanizales.atm.repository;

import co.edu.umanizales.atm.model.Person;

import java.util.List;

/**
 * Repository interface for managing Person entities.
 * Defines data access operations for Person objects.
 */
public interface PersonRepository {

    /**
     * Saves a person to the repository.
     *
     * @param person the person to save
     * @return the saved person
     */
    Person save(Person person);

    /**
     * Retrieves all persons from the repository.
     *
     * @return a list of all persons
     */
    List<Person> findAll();

    /**
     * Finds a person by their name.
     *
     * @param name the name to search for
     * @return the person if found, null otherwise
     */
    Person findByName(String name);

    /**
     * Deletes a person from the repository.
     *
     * @param name the name of the person to delete
     */
    void deleteByName(String name);
}
