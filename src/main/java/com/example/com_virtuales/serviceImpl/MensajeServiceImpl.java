package com.example.com_virtuales.serviceImpl;

import com.example.com_virtuales.generic.GenericServiceImpl;
import com.example.com_virtuales.model.Mensaje;
import com.example.com_virtuales.repository.MensajeRepository;
import com.example.com_virtuales.service.MensajeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MensajeServiceImpl extends GenericServiceImpl<Mensaje, Long> implements MensajeService {

    private final MensajeRepository mensajeRepository;

    @Override
    protected JpaRepository<Mensaje, Long> getRepository() {
        return mensajeRepository;
    }
}
