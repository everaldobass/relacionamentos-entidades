package br.com.onetomany.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.onetomany.models.Postagem;
import br.com.onetomany.repository.PostagemRepository;

@RestController
@RequestMapping("/postagens")

// Controlador para gerenciar as postagens
public class PostagemControle {


    // Injeção de dependência do repositório de postagens
    @Autowired
    private PostagemRepository postagemRepository;

    
     // Endpoint para listar todas as postagens
    @GetMapping("/listar")
    public Iterable<Postagem> listar() {
        return postagemRepository.findAll();
    }


    // Endpoint para cadastrar uma nova postagem
    @PostMapping("/cadastrar")
    public Postagem cadastrar(Postagem postagem) {
        return postagemRepository.save(postagem);
    }

    

}
