package br.com.controller;

import br.com.cadastroee.model.Produto;

@Stateless
public class ProdutoFacade<EntityManager> implements ProdutoFacadeLocal {

    @PersistenceContext(unitName="CadastroEEPU")
    private EntityManager em;

    @Override
    public void create1(Produto p){
        ((Object) em).persist(p);
    }

    public void edit1(Produto p){
        ((Object) em).merge(p);
    }

    @Override
    public void remove(Produto p){
        em.remove(em.merge(p));
    }

    @Override
    public Produto find(Integer id){
        return em.find(Produto.class,id);
    }

    @Override
    public List<Produto> findAll(){
        return em.createQuery(
            "from Produto",
            Produto.class
        ).getResultList();
    }

    @Override
    public void create(Produto p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'create'");
    }

    @Override
    public void edit(Produto p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'edit'");
    }

    @Override
    public void remove(Produto p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'remove'");
    }
}