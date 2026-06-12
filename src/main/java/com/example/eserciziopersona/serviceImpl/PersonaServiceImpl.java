package com.example.eserciziopersona.serviceImpl;

import com.example.eserciziopersona.dto.PersonaDTO;
import com.example.eserciziopersona.entity.Persona;
import com.example.eserciziopersona.repository.PersonaRepository;
import com.example.eserciziopersona.service.PersonaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonaServiceImpl implements PersonaService {

    private final PersonaRepository repository;

    public PersonaServiceImpl(PersonaRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Persona> getAll() {
        return repository.findAll();
    }

    @Override
    public Persona getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Persona create(PersonaDTO dto) {
        Persona persona = new Persona();
        mapDtoToEntity(dto, persona);
        return repository.save(persona);
    }

    @Override
    public Persona update(Long id, PersonaDTO dto) {
        Persona persona = repository.findById(id).orElse(null);
        if (persona == null) return null;

        mapDtoToEntity(dto, persona);
        return repository.save(persona);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    private void mapDtoToEntity(PersonaDTO dto, Persona persona) {
        persona.setNome(dto.getNome());
        persona.setCognome(dto.getCognome());
        persona.setEta(dto.getEta());
        persona.setEmail(dto.getEmail());
        persona.setIndirizzo(dto.getIndirizzo());
    }
}