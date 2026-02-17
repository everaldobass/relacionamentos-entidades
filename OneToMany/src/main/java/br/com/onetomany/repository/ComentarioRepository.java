package br.com.onetomany.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import br.com.onetomany.models.Comentario;

@Repository
public interface ComentarioRepository extends CrudRepository<Comentario, Long> {

}
