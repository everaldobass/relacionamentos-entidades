package br.com.relacionamentos.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "cargos")
@Getter
@Setter


// A classe Cargo representa um cargo na empresa, com atributos como código, nome do cargo e salário.
public class Cargo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    // O campo 'codigo' é a chave primária da entidade Cargo, e seu valor será gerado automaticamente pelo banco de dados.
    private long codigo;
    private String cargo;
    private double salario;

}
