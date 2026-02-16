package br.com.relacionamentos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.relacionamentos.models.Cargo;
import br.com.relacionamentos.repository.CargoRepositorio;

// A classe CargoControle é um controlador REST que gerencia as operações relacionadas à entidade Cargo.
@RestController
@RequestMapping("/cargos")
public class CargoControle {

    // O repositório CargoRepositorio é injetado para permitir o acesso aos dados de cargos no banco de dados.
    @Autowired
    private CargoRepositorio cargoRepositorio;

    // O método listar() retorna uma lista de todos os cargos disponíveis, utilizando o método findAll() do repositório.
    @GetMapping("/listar")
    public Iterable<Cargo> listar() {
        return cargoRepositorio.findAll();
    }


    // O método cadastrar() recebe um objeto Cargo no corpo da requisição e o salva no banco de dados utilizando o método save() do repositório, retornando o cargo cadastrado.
    @PostMapping("/cadastrar")
    public Cargo cadastrar(@RequestBody Cargo cargo) {
        return cargoRepositorio.save(cargo);
    }

}
