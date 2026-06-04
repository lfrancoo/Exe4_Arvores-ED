package br.edu.fateczl.projetoint2.repository;

import br.edu.fateczl.arvore.inteiro.ArvoreInt;

public class ArvoreRepository {

    private ArvoreInt arvore;

    public ArvoreRepository() {
        arvore = new ArvoreInt();
    }

    public void inserir(int dado) {
        arvore.insertLeaf(dado);
    }

    public void remover(int dado) throws Exception {
        arvore.removeChild(dado);
    }

    public void prefixo() throws Exception {
        arvore.prefixSearch();
    }

    public void infixo() throws Exception {
        arvore.infixSearch();
    }

    public void posfixo() throws Exception {
        arvore.postfixSearch();
    }
}
