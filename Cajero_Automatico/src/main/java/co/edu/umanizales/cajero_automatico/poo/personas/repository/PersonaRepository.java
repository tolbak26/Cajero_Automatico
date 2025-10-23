package co.edu.umanizales.cajero_automatico.poo.personas.repository;

import co.edu.umanizales.cajero_automatico.poo.personas.model.Persona;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

// 17. Repositorio (persistencia en memoria)
@Repository
public class PersonaRepository {
    private final List<Persona> personas = new ArrayList<>();

    public List<Persona> findAll() {
        return personas;
    }

    public void save(Persona p) {
        personas.add(p);
    }
}
