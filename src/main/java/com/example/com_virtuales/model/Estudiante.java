package com.example.com_virtuales.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "ESTUDIANTE")
public class Estudiante {
    @Id
    @Column(name = "ID_PERSONA")
    private Long id;

    @OneToOne(fetch = FetchType.EAGER)
    @MapsId
    @JoinColumn(name = "ID_PERSONA")
    private Persona persona;

    @Column(name = "CORREO_ESTUDIANTE", nullable = false, unique = true)
    private String correoEstudiante;
}
