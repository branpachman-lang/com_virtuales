package com.example.com_virtuales.serviceImpl;

import com.example.com_virtuales.generic.GenericServiceImpl;
import com.example.com_virtuales.model.Persona;
import com.example.com_virtuales.repository.PersonaRepository;
import com.example.com_virtuales.service.PersonaService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PersonaServiceImpl extends GenericServiceImpl<Persona, Long> implements PersonaService {

    private final PersonaRepository personaRepository;

    @Override
    protected JpaRepository<Persona, Long> getRepository() {
        return personaRepository;
    }
}
