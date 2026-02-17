package br.com.onetomany.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.onetomany.models.Comentario;
import br.com.onetomany.repository.ComentarioRepository;

// Controlador para gerenciar os comentários
@RestController

@RequestMapping("/comentarios")
public class ComentarioControle {
    
    // Injeção de dependência do repositório de comentários
    @Autowired
    private ComentarioRepository comentarioRepository;


    // Endpoint para listar todos os comentários
    @RequestMapping("/listar")
    public Iterable<Comentario> listar() {
        return comentarioRepository.findAll();
    }


    // Endpoint para cadastrar um novo comentário
    @PostMapping("/cadastrar")
    public Comentario cadastrar(@RequestBody Comentario comentario) {
        return comentarioRepository.save(comentario);
    }

    

}
