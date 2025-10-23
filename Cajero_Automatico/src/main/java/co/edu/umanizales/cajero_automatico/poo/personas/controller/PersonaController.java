package co.edu.umanizales.cajero_automatico.poo.personas.controller;

import co.edu.umanizales.cajero_automatico.poo.personas.dto.PersonaDTO;
import co.edu.umanizales.cajero_automatico.poo.personas.service.PersonaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// 13-17. Estructura simulada de API REST (Spring Boot)
@RestController
@RequestMapping("/api/personas")
public class PersonaController {

    private final PersonaService service;

    // 16. Inyección de Dependencias
    public PersonaController(PersonaService service) {
        this.service = service;
    }

    // 15. CRUD (parcial: listar y crear)
    @GetMapping
    public List<PersonaDTO> listar() {
        return service.listarPersonas();
    }

    @PostMapping
    public void crear(@RequestBody PersonaDTO dto) {
        service.crearPersona(dto);
    }
}
