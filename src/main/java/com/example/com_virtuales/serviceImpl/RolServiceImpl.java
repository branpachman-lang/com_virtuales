package com.example.com_virtuales.serviceImpl;

import com.example.com_virtuales.generic.GenericServiceImpl;
import com.example.com_virtuales.model.Rol;
import com.example.com_virtuales.repository.RolRepository;
import com.example.com_virtuales.service.RolService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RolServiceImpl extends GenericServiceImpl<Rol, Long> implements RolService {

    private final RolRepository rolRepository;

    @Override
    protected JpaRepository<Rol, Long> getRepository() {
        return rolRepository;
    }
}
