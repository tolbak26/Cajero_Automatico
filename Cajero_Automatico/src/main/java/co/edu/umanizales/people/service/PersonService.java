package co.edu.umanizales.people.service;

import co.edu.umanizales.people.dto.PersonDTO;
import co.edu.umanizales.people.model.Person;
import co.edu.umanizales.people.repository.PersonRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PersonService {
    private final PersonRepository repo;

    public PersonService(PersonRepository repo) {
        this.repo = repo;
    }

    public List<PersonDTO> listPeople() {
        return repo.findAll().stream()
                .map(p -> new PersonDTO(p.getName(), p.getAge()))
                .collect(Collectors.toList());
    }

    public void createPerson(PersonDTO dto) {
        repo.save(new Person(dto.getName(), dto.getAge()));
    }
}
