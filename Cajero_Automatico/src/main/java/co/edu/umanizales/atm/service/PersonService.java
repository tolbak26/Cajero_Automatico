package co.edu.umanizales.atm.service;

import co.edu.umanizales.atm.dto.PersonDTO;
import co.edu.umanizales.atm.model.Person;
import co.edu.umanizales.atm.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation for managing Person entities.
 * Contains business logic for person-related operations.
 */
@Service
public class PersonService {

    private final PersonRepository personRepository;

    /**
     * Constructs a new PersonService with the specified repository.
     *
     * @param personRepository the person repository to use
     */
    @Autowired
    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    /**
     * Retrieves all persons and converts them to DTOs.
     *
     * @return a list of person DTOs
     */
    public List<PersonDTO> listPeople() {
        return personRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Creates a new person from the provided DTO.
     *
     * @param dto the person data to create
     * @return the created person as a DTO
     */
    public PersonDTO createPerson(PersonDTO dto) {
        Person person = new Person(dto.getName(), dto.getAge());
        Person savedPerson = personRepository.save(person);
        return convertToDTO(savedPerson);
    }

    /**
     * Converts a Person entity to a PersonDTO.
     *
     * @param person the person to convert
     * @return the converted DTO
     */
    private PersonDTO convertToDTO(Person person) {
        if (person == null) {
            return null;
        }
        PersonDTO dto = new PersonDTO();
        dto.setName(person.getName());
        dto.setAge(person.getAge());
        return dto;
    }

    /**
     * Converts a PersonDTO to a Person entity.
     *
     * @param dto the DTO to convert
     * @return the converted Person entity
     */
    private Person convertToEntity(PersonDTO dto) {
        if (dto == null) {
            return null;
        }
        return new Person(dto.getName(), dto.getAge());
    }
}
