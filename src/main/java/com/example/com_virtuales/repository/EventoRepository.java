package com.example.com_virtuales.repository;

import com.example.com_virtuales.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventoRepository extends JpaRepository<Evento, Long> {
}
