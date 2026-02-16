package br.com.relacionamentos.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import br.com.relacionamentos.models.Colaborador;

// A interface ColaboradorRepositorio é um repositório Spring Data que fornece operações CRUD para a entidade Colaborador.
@Repository
public interface ColaboradorRepositorio extends CrudRepository<Colaborador, Long>{

}
