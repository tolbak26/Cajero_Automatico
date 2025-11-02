package co.edu.umanizales.atm.controller;

import co.edu.umanizales.atm.dto.PersonDTO;
import co.edu.umanizales.atm.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

/**
 * REST controller for managing Person entities.
 * Exposes endpoints for CRUD operations on Person resources.
 */
@RestController
@RequestMapping("/api/people")
public class PersonController {

    private final PersonService personService;

    /**
     * Constructs a new PersonController with the specified service.
     *
     * @param personService the person service to use
     */
    @Autowired
    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    /**
     * GET  /api/people : Get all people.
     *
     * @return the ResponseEntity with status 200 (OK) and the list of people
     */
    @GetMapping
    public ResponseEntity<List<PersonDTO>> getAllPeople() {
        List<PersonDTO> people = personService.listPeople();
        return new ResponseEntity<>(people, HttpStatus.OK);
    }

    /**
     * POST  /api/people : Create a new person.
     *
     * @param personDTO the person to create
     * @return the ResponseEntity with status 201 (Created) and the created person in body,
     * or with status 400 (Bad Request) if the person has an ID
     */
    @PostMapping
    public ResponseEntity<PersonDTO> createPerson(@Valid @RequestBody PersonDTO personDTO) {
        PersonDTO result = personService.createPerson(personDTO);
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    // Note: Additional endpoints (GET /{id}, PUT /{id}, DELETE /{id}) can be added as needed
    // They would require corresponding methods in the service and repository layers.
}
