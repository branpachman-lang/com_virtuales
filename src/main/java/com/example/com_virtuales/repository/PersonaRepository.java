package com.example.com_virtuales.repository;

import com.example.com_virtuales.model.Persona;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonaRepository extends JpaRepository<Persona, Long> {
}
