package com.example.com_virtuales.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "COMENTARIO")
public class Comentario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_COMENTARIO")
    private Long id;

    @Lob
    @Column(name = "CONTENIDO", nullable = false)
    private String contenido;

    @Column(name = "FECHA_COMENTARIO", nullable = false)
    private LocalDateTime fechaComentario;

    @Column(name = "FECHA_EDICION")
    private LocalDateTime fechaEdicion;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ID_DEBATE", nullable = false)
    private Debate debate;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ID_PERSONA", nullable = false)
    private Persona persona;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "RESPONDER_A")
    private Comentario responderA;
}
