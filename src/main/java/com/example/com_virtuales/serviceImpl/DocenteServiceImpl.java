package com.example.com_virtuales.serviceImpl;

import com.example.com_virtuales.generic.GenericServiceImpl;
import com.example.com_virtuales.model.Docente;
import com.example.com_virtuales.repository.DocenteRepository;
import com.example.com_virtuales.service.DocenteService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DocenteServiceImpl extends GenericServiceImpl<Docente, Long> implements DocenteService {

    private final DocenteRepository docenteRepository;

    @Override
    protected JpaRepository<Docente, Long> getRepository() {
        return docenteRepository;
    }
}
