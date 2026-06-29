package com.example.com_virtuales.serviceImpl;

import com.example.com_virtuales.generic.GenericServiceImpl;
import com.example.com_virtuales.model.Comentario;
import com.example.com_virtuales.repository.ComentarioRepository;
import com.example.com_virtuales.service.ComentarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ComentarioServiceImpl extends GenericServiceImpl<Comentario, Long> implements ComentarioService {

    private final ComentarioRepository comentarioRepository;

    @Override
    protected JpaRepository<Comentario, Long> getRepository() {
        return comentarioRepository;
    }
}
