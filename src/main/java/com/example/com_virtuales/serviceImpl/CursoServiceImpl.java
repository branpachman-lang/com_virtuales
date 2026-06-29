package com.example.com_virtuales.serviceImpl;

import com.example.com_virtuales.generic.GenericServiceImpl;
import com.example.com_virtuales.model.Curso;
import com.example.com_virtuales.repository.CursoRepository;
import com.example.com_virtuales.service.CursoService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CursoServiceImpl extends GenericServiceImpl<Curso, Long> implements CursoService {

    private final CursoRepository cursoRepository;

    @Override
    protected JpaRepository<Curso, Long> getRepository() {
        return cursoRepository;
    }
}
