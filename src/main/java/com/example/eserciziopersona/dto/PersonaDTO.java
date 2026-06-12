package com.example.eserciziopersona.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PersonaDTO {

    private String nome;
    private String cognome;
    private Integer eta;
    private String email;
    private String indirizzo;
}