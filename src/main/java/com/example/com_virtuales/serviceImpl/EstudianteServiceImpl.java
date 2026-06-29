package com.example.com_virtuales.serviceImpl;

import com.example.com_virtuales.generic.GenericServiceImpl;
import com.example.com_virtuales.model.Estudiante;
import com.example.com_virtuales.repository.EstudianteRepository;
import com.example.com_virtuales.service.EstudianteService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EstudianteServiceImpl extends GenericServiceImpl<Estudiante, Long> implements EstudianteService {

    private final EstudianteRepository estudianteRepository;

    @Override
    protected JpaRepository<Estudiante, Long> getRepository() {
        return estudianteRepository;
    }
}
