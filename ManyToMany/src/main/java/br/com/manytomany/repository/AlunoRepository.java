package br.com.manytomany.repository;

import org.springframework.data.repository.CrudRepository;

import br.com.manytomany.models.Aluno;

public interface AlunoRepository extends CrudRepository<Aluno, Long> {
    Aluno findById(int id);
}
