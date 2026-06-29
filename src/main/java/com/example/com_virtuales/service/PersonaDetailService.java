package com.example.com_virtuales.service;

import com.example.com_virtuales.model.Persona;
import com.example.com_virtuales.repository.DocenteRepository;
import com.example.com_virtuales.repository.EmpleadoRepository;
import com.example.com_virtuales.repository.EstudianteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Autenticacion unificada: el "username" que se ingresa en el login
 * es el correo institucional (de EMPLEADO, DOCENTE o ESTUDIANTE).
 * A partir de ese correo se ubica la PERSONA y se asigna su ROL.
 */
@Service
@RequiredArgsConstructor
public class PersonaDetailService implements UserDetailsService {

    private final EmpleadoRepository empleadoRepository;
    private final DocenteRepository docenteRepository;
    private final EstudianteRepository estudianteRepository;

    @Override
    public UserDetails loadUserByUsername(String correo) throws UsernameNotFoundException {
        Persona persona = empleadoRepository.findByCorreoEmpleadoIgnoreCase(correo)
                .map(e -> e.getPersona())
                .or(() -> docenteRepository.findByCorreoDocenteIgnoreCase(correo).map(d -> d.getPersona()))
                .or(() -> estudianteRepository.findByCorreoEstudianteIgnoreCase(correo).map(es -> es.getPersona()))
                .orElseThrow(() -> new UsernameNotFoundException("Correo no registrado: " + correo));

        List<GrantedAuthority> authorities = List.of(
                new SimpleGrantedAuthority("ROLE_" + persona.getRol().getNombreRol().toUpperCase())
        );

        return new User(
                correo,
                persona.getContrasena(),
                true,
                true,
                true,
                true,
                authorities
        );
    }
}
