package com.airlegacy.comentario.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "comentarios")
public class Comentario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String texto;

    // ID del Post al que pertenece este comentario
    @Column(nullable = false)
    private Long postId;

    // ID del Usuario que escribió el comentario
    @Column(nullable = false)
    private Long userId;

    // Agregamos la fecha automáticamente para que quede pro
    private LocalDateTime fechaCreacion;

    @PrePersist
    public void prePersist() {
        this.fechaCreacion = LocalDateTime.now();
    }
}