package com.airlegacy.comentario.repository;

import com.airlegacy.comentario.model.Comentario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ComentarioRepository extends JpaRepository<Comentario, Long> {
    // Buscar comentarios filtrando por el ID del Post
    List<Comentario> findByPostId(Long postId);
}