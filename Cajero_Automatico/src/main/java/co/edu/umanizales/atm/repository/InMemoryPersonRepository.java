package co.edu.umanizales.atm.repository;

import co.edu.umanizales.atm.model.Person;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Simple in-memory implementation of PersonRepository.
 * This is suitable for development and testing purposes.
 */
@Repository
public class InMemoryPersonRepository implements PersonRepository {

    private final List<Person> people = new CopyOnWriteArrayList<>();

    @Override
    public Person save(Person person) {
        // If a person with the same name exists, replace it
        deleteByName(person.getName());
        people.add(person);
        return person;
    }

    @Override
    public List<Person> findAll() {
        return Collections.unmodifiableList(new ArrayList<>(people));
    }

    @Override
    public Person findByName(String name) {
        return people.stream()
                .filter(p -> p.getName() != null && p.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void deleteByName(String name) {
        people.removeIf(p -> p.getName() != null && p.getName().equalsIgnoreCase(name));
    }
}
