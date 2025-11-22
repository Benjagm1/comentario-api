package com.airlegacy.comentario.controller;

import com.airlegacy.comentario.model.Comentario;
import com.airlegacy.comentario.service.ComentarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
@Tag(name = "Comentarios", description = "Gestión de opiniones en las publicaciones (Crear, Listar, Editar, Borrar)")
public class ComentarioController {

    @Autowired
    private ComentarioService comentarioService;

    // 1. POST /api/posts/{postId}/comments
    @Operation(summary = "Publicar un comentario", description = "Añade un nuevo comentario a un post específico.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Comentario creado exitosamente"),
        @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping("/posts/{postId}/comments")
    public ResponseEntity<Comentario> crearComentario(
            @Parameter(description = "ID de la publicación donde se comenta") 
            @PathVariable Long postId,
            
            @Parameter(description = "ID del usuario (Simulado por Header)") 
            @RequestHeader(value = "UsuarioId", defaultValue = "1") Long userId,
            
            @RequestBody Map<String, String> body) {
        
        String texto = body.get("texto");
        Comentario nuevo = comentarioService.crearComentario(postId, userId, texto);
        return ResponseEntity.ok(nuevo);
    }

    // 2. GET /api/posts/{postId}/comments
    @Operation(summary = "Listar comentarios", description = "Obtiene todos los comentarios asociados a una publicación.")
    @GetMapping("/posts/{postId}/comments")
    public ResponseEntity<List<Comentario>> listarComentarios(
            @Parameter(description = "ID de la publicación") 
            @PathVariable Long postId) {
        return ResponseEntity.ok(comentarioService.obtenerComentariosDeUnPost(postId));
    }

    // 3. PUT /api/comments/{commentId}
    @Operation(summary = "Editar comentario", description = "Actualiza el texto de un comentario. Requiere ser el autor original.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Comentario actualizado"),
        @ApiResponse(responseCode = "403", description = "No tienes permiso (No eres el autor)"),
        @ApiResponse(responseCode = "404", description = "Comentario no encontrado")
    })
    @PutMapping("/comments/{commentId}")
    public ResponseEntity<?> actualizarComentario(
            @Parameter(description = "ID del comentario a editar") 
            @PathVariable Long commentId,
            
            @Parameter(description = "ID del usuario que intenta editar") 
            @RequestHeader(value = "UsuarioId", defaultValue = "1") Long userId,
            
            @RequestBody Map<String, String> body) {
        
        try {
            String texto = body.get("texto");
            Comentario actualizado = comentarioService.actualizarComentario(commentId, userId, texto);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.status(403).body(e.getMessage());
        }
    }

    // 4. DELETE /api/comments/{commentId}
    @Operation(summary = "Eliminar comentario", description = "Borra un comentario permanentemente. Requiere ser el autor original.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Eliminado correctamente"),
        @ApiResponse(responseCode = "403", description = "No tienes permiso para eliminarlo"),
        @ApiResponse(responseCode = "404", description = "El comentario no existe")
    })
    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<?> eliminarComentario(
            @Parameter(description = "ID del comentario a eliminar") 
            @PathVariable Long commentId,
            
            @RequestHeader(value = "UsuarioId", defaultValue = "1") Long userId) {
        
        try {
            boolean eliminado = comentarioService.eliminarComentario(commentId, userId);
            if (eliminado) {
                return ResponseEntity.ok("Comentario eliminado correctamente");
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (RuntimeException e) {
            return ResponseEntity.status(403).body(e.getMessage());
        }
    }
}