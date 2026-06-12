package com.example.eserciziopersona.controller;

import com.example.eserciziopersona.dto.PersonaDTO;
import com.example.eserciziopersona.entity.Persona;
import com.example.eserciziopersona.service.PersonaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/persone")
public class PersonaController {

    private final PersonaService service;

    public PersonaController(PersonaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Persona> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Persona getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Persona create(@RequestBody PersonaDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public Persona update(@PathVariable Long id, @RequestBody PersonaDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}