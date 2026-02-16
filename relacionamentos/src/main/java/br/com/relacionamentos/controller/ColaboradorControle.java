package br.com.relacionamentos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.relacionamentos.models.Colaborador;
import br.com.relacionamentos.repository.ColaboradorRepositorio;

@RestController
@RequestMapping("/colaboradores")
public class ColaboradorControle {

    @Autowired
    private ColaboradorRepositorio colaboradorRepositorio;

    @GetMapping("/listar")
    public Iterable<Colaborador> listar() {
        return colaboradorRepositorio.findAll();
    }

    @PostMapping("/cadastrar")
    public Colaborador cadastrar(@RequestBody Colaborador colaborador) {
        return colaboradorRepositorio.save(colaborador);
    }

}
