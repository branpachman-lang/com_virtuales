package com.example.com_virtuales.serviceImpl;

import com.example.com_virtuales.generic.GenericServiceImpl;
import com.example.com_virtuales.model.Evento;
import com.example.com_virtuales.repository.EventoRepository;
import com.example.com_virtuales.service.EventoService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EventoServiceImpl extends GenericServiceImpl<Evento, Long> implements EventoService {

    private final EventoRepository eventoRepository;

    @Override
    protected JpaRepository<Evento, Long> getRepository() {
        return eventoRepository;
    }
}
