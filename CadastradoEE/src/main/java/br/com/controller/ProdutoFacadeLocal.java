package br.com.controller;

import java.util.List;
import br.com.cadastroee.model.Produto;

public interface ProdutoFacadeLocal {

    void create(Produto p);

    void edit(Produto p);

    void remove(Produto p);

    Produto find(Integer id);

    List<Produto> findAll();

    void create1(Produto p);

    void edit1(Produto p);
}