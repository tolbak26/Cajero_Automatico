package co.edu.umanizales.people.controller;

import co.edu.umanizales.people.dto.PersonDTO;
import co.edu.umanizales.people.service.PersonService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Simulated REST API structure (Spring Boot)
@RestController
@RequestMapping("/api/people")
public class PersonController {

    private final PersonService service;

    public PersonController(PersonService service) {
        this.service = service;
    }

    // CRUD (partial: list and create)
    @GetMapping
    public List<PersonDTO> list() {
        return service.listPeople();
    }

    @PostMapping
    public void create(@RequestBody PersonDTO dto) {
        service.createPerson(dto);
    }
}
