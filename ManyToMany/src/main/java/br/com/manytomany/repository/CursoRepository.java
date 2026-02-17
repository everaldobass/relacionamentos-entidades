package br.com.manytomany.repository;

import org.springframework.data.repository.CrudRepository;
import br.com.manytomany.models.Curso;

public interface CursoRepository extends CrudRepository<Curso, Long> {
    Curso findById(int id);
}
