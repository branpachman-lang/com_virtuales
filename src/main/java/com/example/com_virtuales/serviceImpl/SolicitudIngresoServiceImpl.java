package com.example.com_virtuales.serviceImpl;

import com.example.com_virtuales.generic.GenericServiceImpl;
import com.example.com_virtuales.model.SolicitudIngreso;
import com.example.com_virtuales.repository.SolicitudIngresoRepository;
import com.example.com_virtuales.service.SolicitudIngresoService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SolicitudIngresoServiceImpl extends GenericServiceImpl<SolicitudIngreso, Long> implements SolicitudIngresoService {

    private final SolicitudIngresoRepository solicitudRepository;

    @Override
    protected JpaRepository<SolicitudIngreso, Long> getRepository() {
        return solicitudRepository;
    }
}
