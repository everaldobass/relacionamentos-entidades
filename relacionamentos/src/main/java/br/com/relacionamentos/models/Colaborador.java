package br.com.relacionamentos.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "colaboradores")
@Getter
@Setter

// A classe Colaborador representa um colaborador na empresa, com um relacionamento 1:1 com a classe Cargo.
public class Colaborador {
    
    // A anotação @Id indica que o campo 'codigo' é a chave primária da entidade.
    // A anotação @GeneratedValue com a estratégia IDENTITY indica que o valor do campo 'codigo' será gerado automaticamente pelo banco de dados, geralmente como um número sequencial.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long codigo;

    private String nome;

    // Relacionamento 1:1 com Cargo
    @OneToOne 
    // Especifica a coluna de junção para o relacionamento
    @JoinColumn(name = "codigo_cargo", referencedColumnName = "codigo")
    private Cargo cargo;

}
