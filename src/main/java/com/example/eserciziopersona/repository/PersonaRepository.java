package com.example.eserciziopersona.repository;

import com.example.eserciziopersona.entity.Persona;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonaRepository extends JpaRepository<Persona, Long> {
}