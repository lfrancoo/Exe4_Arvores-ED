package br.edu.fateczl.projetoint2.view;

import br.edu.fateczl.projetoint2.controller.ArvoreController;

public class Main {

    public static void main(String[] args) {

        // a) Vetor fixo
        int[] valores = {7, 8, 3, 4, 2, 1, 6, 5};

        // b) Inicialização da BST
        ArvoreController controller = new ArvoreController();

        // c) Inserção
        System.out.println("=== Inserindo valores na BST ===");
        for (int v : valores) {
            controller.inserir(v);
            System.out.println("Inserido: " + v);
        }

        // d) Remoção de 7 e 6
        try {
            System.out.println("\n=== Removendo 7 e 6 ===");
            controller.remover(7);
            System.out.println("7 removido.");
            controller.remover(6);
            System.out.println("6 removido.");
        } catch (Exception e) {
            System.err.println("Erro na remoção: " + e.getMessage());
        }

        // e) Traversals pós-remoção
        try {
            System.out.println("\n=== Pré-fixo ===");
            controller.prefixo();
            System.out.println();

            System.out.println("\n=== In-fixo ===");
            controller.infixo();
            System.out.println();

            System.out.println("\n=== Pós-fixo ===");
            controller.posfixo();
            System.out.println();

        } catch (Exception e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }
}