package com.example.com_virtuales.repository;

import com.example.com_virtuales.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
    Optional<Empleado> findByCorreoEmpleadoIgnoreCase(String correo);
}
