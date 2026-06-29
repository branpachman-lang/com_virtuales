package com.example.com_virtuales.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "DEBATE")
public class Debate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_DEBATE")
    private Long id;

    @Column(name = "TITULO", nullable = false)
    private String titulo;

    @Lob
    @Column(name = "DESCRIPCION")
    private String descripcion;

    @Column(name = "FECHA_CREACION", nullable = false)
    private LocalDate fechaCreacion;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ID_CURSO", nullable = false)
    private Curso curso;
}
