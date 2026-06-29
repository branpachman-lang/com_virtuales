package com.example.com_virtuales.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "COMUNIDAD")
public class Comunidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_COMUNIDAD")
    private Long id;

    @Column(name = "NOMBRE", nullable = false)
    private String nombre;

    @Lob
    @Column(name = "DESCRIPCION")
    private String descripcion;

    @Column(name = "IMG")
    private String img;

    @Column(name = "TIPO_COM", nullable = false)
    private String tipoCom;

    @Column(name = "CATEGORIA", nullable = false)
    private String categoria;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ID_CREADOR", nullable = false)
    private Empleado creador;
}
