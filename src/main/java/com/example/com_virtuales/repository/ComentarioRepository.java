package com.example.com_virtuales.repository;

import com.example.com_virtuales.model.Comentario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComentarioRepository extends JpaRepository<Comentario, Long> {
}
