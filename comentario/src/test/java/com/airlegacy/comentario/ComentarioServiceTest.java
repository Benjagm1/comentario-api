package com.airlegacy.comentario;

import com.airlegacy.comentario.model.Comentario;
import com.airlegacy.comentario.repository.ComentarioRepository;
import com.airlegacy.comentario.service.ComentarioService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class) // 1. Activa Mockito
public class ComentarioServiceTest {

    @Mock // 2. Creamos un repositorio "falso"
    private ComentarioRepository comentarioRepository;

    @InjectMocks // 3. Inyectamos el falso dentro del servicio real
    private ComentarioService comentarioService;

    @Test
    public void deberiaCrearComentarioExitosamente() {
        // A. PREPARAR (Arrange)
        // Datos de prueba
        Long postId = 10L;
        Long userId = 5L;
        String texto = "Esto es un test con Mockito";

        // Simulamos que cuando el repositorio guarde, devuelva un comentario con ID 1
        Comentario comentarioSimulado = new Comentario();
        comentarioSimulado.setId(1L);
        comentarioSimulado.setTexto(texto);
        comentarioSimulado.setPostId(postId);
        comentarioSimulado.setUserId(userId);

        // Aquí está la magia de Mockito: "Cuando llames a save, devuelve esto"
        when(comentarioRepository.save(any(Comentario.class))).thenReturn(comentarioSimulado);

        // B. ACTUAR (Act)
        Comentario resultado = comentarioService.crearComentario(postId, userId, texto);

        // C. VERIFICAR (Assert)
        assertNotNull(resultado); // Que no sea nulo
        assertEquals(1L, resultado.getId()); // Que tenga ID 1
        assertEquals("Esto es un test con Mockito", resultado.getTexto()); // Que el texto sea igual
        
        System.out.println("--> Test de Mockito: ¡Pasó exitosamente!");
    }
}