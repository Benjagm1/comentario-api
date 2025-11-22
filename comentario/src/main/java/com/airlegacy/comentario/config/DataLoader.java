package com.airlegacy.comentario.config;

import com.airlegacy.comentario.model.Comentario;
import com.airlegacy.comentario.repository.ComentarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner initDatabase(ComentarioRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                Comentario c = new Comentario();
                c.setTexto("¡Gran post! Me sirvió mucho.");
                c.setPostId(100L); // Fingimos que es el Post #100
                c.setUserId(1L);
                repository.save(c);
                System.out.println("--> DataLoader: Comentario de prueba creado.");
            }
        };
    }
}