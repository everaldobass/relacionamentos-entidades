package br.com.onetomany.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import br.com.onetomany.models.Postagem;

@Repository
public interface PostagemRepository extends CrudRepository<Postagem, Long> {

}
