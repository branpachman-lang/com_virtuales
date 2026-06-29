package com.example.com_virtuales.repository;

import com.example.com_virtuales.model.Docente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DocenteRepository extends JpaRepository<Docente, Long> {
    Optional<Docente> findByCorreoDocenteIgnoreCase(String correo);
}
