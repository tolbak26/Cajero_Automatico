package co.edu.umanizales.cajero_automatico.poo.personas.service;

import co.edu.umanizales.cajero_automatico.poo.personas.dto.PersonaDTO;
import co.edu.umanizales.cajero_automatico.poo.personas.model.Persona;
import co.edu.umanizales.cajero_automatico.poo.personas.repository.PersonaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PersonaService {
    private final PersonaRepository repo;

    public PersonaService(PersonaRepository repo) {
        this.repo = repo;
    }

    public List<PersonaDTO> listarPersonas() {
        return repo.findAll().stream()
                .map(p -> new PersonaDTO(p.getNombre(), p.getEdad()))
                .collect(Collectors.toList());
    }

    public void crearPersona(PersonaDTO dto) {
        repo.save(new Persona(dto.getNombre(), dto.getEdad()));
    }
}
