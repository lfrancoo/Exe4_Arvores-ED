package br.edu.fateczl.projetoint2.controller;

import br.edu.fateczl.projetoint2.service.ArvoreService;

public class ArvoreController {

    private ArvoreService service;

    public ArvoreController() {
        service = new ArvoreService();
    }

    public void inserir(int dado) {
        service.inserir(dado);
    }

    public void remover(int dado) throws Exception {
        service.remover(dado);
    }

    public void prefixo() throws Exception {
        service.prefixo();
    }

    public void infixo() throws Exception {
        service.infixo();
    }

    public void posfixo() throws Exception {
        service.posfixo();
    }
}