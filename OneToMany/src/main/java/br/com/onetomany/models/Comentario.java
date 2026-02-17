package br.com.onetomany.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "comentarios")

@Getter
@Setter

// Modelo de entidade para representar um comentário
public class Comentario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    
    private Long codigo;

    @Column(name = "autor", nullable = false)
    private String autor;
    
    @Column(name = "texto", nullable = false)
    private String texto;

}
