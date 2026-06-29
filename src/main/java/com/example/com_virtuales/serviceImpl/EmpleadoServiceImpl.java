package com.example.com_virtuales.serviceImpl;

import com.example.com_virtuales.generic.GenericServiceImpl;
import com.example.com_virtuales.model.Empleado;
import com.example.com_virtuales.repository.EmpleadoRepository;
import com.example.com_virtuales.service.EmpleadoService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmpleadoServiceImpl extends GenericServiceImpl<Empleado, Long> implements EmpleadoService {

    private final EmpleadoRepository empleadoRepository;

    @Override
    protected JpaRepository<Empleado, Long> getRepository() {
        return empleadoRepository;
    }
}
