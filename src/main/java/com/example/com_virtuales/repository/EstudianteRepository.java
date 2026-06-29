package com.example.com_virtuales.repository;

import com.example.com_virtuales.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    Optional<Estudiante> findByCorreoEstudianteIgnoreCase(String correo);
}
