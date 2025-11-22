package com.airlegacy.comentario.service;

import com.airlegacy.comentario.model.Comentario;
import com.airlegacy.comentario.repository.ComentarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComentarioService {

    @Autowired
    private ComentarioRepository comentarioRepository;

    // Crear comentario asociado a un post y un usuario
    public Comentario crearComentario(Long postId, Long userId, String texto) {
        Comentario comentario = new Comentario();
        comentario.setPostId(postId);
        comentario.setUserId(userId);
        comentario.setTexto(texto);
        return comentarioRepository.save(comentario);
    }

    // Listar comentarios de un post
    public List<Comentario> obtenerComentariosDeUnPost(Long postId) {
        return comentarioRepository.findByPostId(postId);
    }

    // Editar comentario (Solo si eres el dueño)
    public Comentario actualizarComentario(Long commentId, Long userId, String nuevoTexto) {
        Comentario comentario = comentarioRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Comentario no encontrado"));

        if (!comentario.getUserId().equals(userId)) {
            throw new RuntimeException("No tienes permiso para editar este comentario");
        }

        comentario.setTexto(nuevoTexto);
        return comentarioRepository.save(comentario);
    }

    // Eliminar comentario (Solo si eres el dueño)
    public boolean eliminarComentario(Long commentId, Long userId) {
        Comentario comentario = comentarioRepository.findById(commentId)
                .orElse(null);

        if (comentario == null) return false;

        if (!comentario.getUserId().equals(userId)) {
            throw new RuntimeException("No tienes permiso para eliminar este comentario");
        }

        comentarioRepository.delete(comentario);
        return true;
    }
}