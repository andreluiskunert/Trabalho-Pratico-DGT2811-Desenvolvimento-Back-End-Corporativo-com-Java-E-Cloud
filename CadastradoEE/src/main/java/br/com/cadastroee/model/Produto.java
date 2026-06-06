package br.com.cadastroee.model;

import jakarta.persistence.*;

@Entity
@Table(name="produto")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nome;
    private Integer quantidade;
    private Float precoVenda;

    public Produto(){}

    // getters e setters
}