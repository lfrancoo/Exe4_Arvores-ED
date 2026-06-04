package br.edu.fateczl.projetoint2.service;

import br.edu.fateczl.projetoint2.repository.ArvoreRepository;

public class ArvoreService {

    private ArvoreRepository repository;

    public ArvoreService() {
        repository = new ArvoreRepository();
    }

    public void inserir(int dado) {
        repository.inserir(dado);
    }

    public void remover(int dado) throws Exception {
        repository.remover(dado);
    }

    public void prefixo() throws Exception {
        repository.prefixo();
    }

    public void infixo() throws Exception {
        repository.infixo();
    }

    public void posfixo() throws Exception {
        repository.posfixo();
    }
}