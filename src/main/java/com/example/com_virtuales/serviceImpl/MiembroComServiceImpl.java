package com.example.com_virtuales.serviceImpl;

import com.example.com_virtuales.generic.GenericServiceImpl;
import com.example.com_virtuales.model.MiembroCom;
import com.example.com_virtuales.repository.MiembroComRepository;
import com.example.com_virtuales.service.MiembroComService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MiembroComServiceImpl extends GenericServiceImpl<MiembroCom, Long> implements MiembroComService {

    private final MiembroComRepository miembroComRepository;

    @Override
    protected JpaRepository<MiembroCom, Long> getRepository() {
        return miembroComRepository;
    }
}
