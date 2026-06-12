package com.example.eserciziopersona.service;

import com.example.eserciziopersona.dto.PersonaDTO;
import com.example.eserciziopersona.entity.Persona;

import java.util.List;

public interface PersonaService {

    List<Persona> getAll();

    Persona getById(Long id);

    Persona create(PersonaDTO dto);

    Persona update(Long id, PersonaDTO dto);

    void delete(Long id);
}