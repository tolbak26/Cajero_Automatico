package co.edu.umanizales.people.repository;

import co.edu.umanizales.people.model.Person;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

// In-memory repository
@Repository
public class PersonRepository {
    private final List<Person> people = new ArrayList<>();

    public List<Person> findAll() {
        return people;
    }

    public void save(Person p) {
        people.add(p);
    }
}
