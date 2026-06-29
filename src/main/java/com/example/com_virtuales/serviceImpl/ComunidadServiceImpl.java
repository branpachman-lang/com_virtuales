package com.example.com_virtuales.serviceImpl;

import com.example.com_virtuales.generic.GenericServiceImpl;
import com.example.com_virtuales.model.Comunidad;
import com.example.com_virtuales.repository.ComunidadRepository;
import com.example.com_virtuales.service.ComunidadService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ComunidadServiceImpl extends GenericServiceImpl<Comunidad, Long> implements ComunidadService {

    private final ComunidadRepository comunidadRepository;

    @Override
    protected JpaRepository<Comunidad, Long> getRepository() {
        return comunidadRepository;
    }
}
