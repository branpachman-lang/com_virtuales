package com.example.com_virtuales.serviceImpl;

import com.example.com_virtuales.generic.GenericServiceImpl;
import com.example.com_virtuales.model.Recurso;
import com.example.com_virtuales.repository.RecursoRepository;
import com.example.com_virtuales.service.RecursoService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RecursoServiceImpl extends GenericServiceImpl<Recurso, Long> implements RecursoService {

    private final RecursoRepository recursoRepository;

    @Override
    protected JpaRepository<Recurso, Long> getRepository() {
        return recursoRepository;
    }
}
