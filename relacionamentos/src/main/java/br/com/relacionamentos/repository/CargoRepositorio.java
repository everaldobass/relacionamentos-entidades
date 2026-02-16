package br.com.relacionamentos.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import br.com.relacionamentos.models.Cargo;

// A interface CargoRepositorio é um repositório Spring Data que fornece operações CRUD para a entidade Cargo.
@Repository
public interface CargoRepositorio extends CrudRepository<Cargo, Long> {

}
