package com.example.com_virtuales.serviceImpl;

import com.example.com_virtuales.generic.GenericServiceImpl;
import com.example.com_virtuales.model.Notificacion;
import com.example.com_virtuales.repository.NotificacionRepository;
import com.example.com_virtuales.service.NotificacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificacionServiceImpl extends GenericServiceImpl<Notificacion, Long> implements NotificacionService {

    private final NotificacionRepository notificacionRepository;

    @Override
    protected JpaRepository<Notificacion, Long> getRepository() {
        return notificacionRepository;
    }
}
