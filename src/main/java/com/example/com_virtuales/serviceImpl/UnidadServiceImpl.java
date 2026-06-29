package com.example.com_virtuales.serviceImpl;

import com.example.com_virtuales.generic.GenericServiceImpl;
import com.example.com_virtuales.model.Unidad;
import com.example.com_virtuales.repository.UnidadRepository;
import com.example.com_virtuales.service.UnidadService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UnidadServiceImpl extends GenericServiceImpl<Unidad, Long> implements UnidadService {

    private final UnidadRepository unidadRepository;

    @Override
    protected JpaRepository<Unidad, Long> getRepository() {
        return unidadRepository;
    }
}
