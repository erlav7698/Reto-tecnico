package com.nttdata.retotecnico.controller;

import com.nttdata.retotecnico.model.Persona;
import com.nttdata.retotecnico.service.PersonaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/personas")
@CrossOrigin(origins = "*") // permite llamadas desde el frontend
public class PersonaController {

    private final PersonaService personaService;

    public PersonaController(PersonaService personaService) {
        this.personaService = personaService;
    }

    @GetMapping
    public List<Persona> obtenerPersonas(@RequestParam(defaultValue = "10") int cantidad) {
        return personaService.obtenerPersonas(cantidad);
    }
}
