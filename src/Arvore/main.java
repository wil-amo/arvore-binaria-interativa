package Arvore;

import Arvore.Model.Obj;

public class main {
    public static void main(String[] args){

        ArvoreBinaria<Obj> minhaArvore = new ArvoreBinaria<>();

        minhaArvore.inserir(new Obj(13));
        minhaArvore.inserir(new Obj(10));
        minhaArvore.inserir(new Obj(25));
        minhaArvore.inserir(new Obj(2));
        minhaArvore.inserir(new Obj(12));
        minhaArvore.inserir(new Obj(20));
        minhaArvore.inserir(new Obj(31));
        minhaArvore.inserir(new Obj(29));
        minhaArvore.inserir(new Obj(32));
        minhaArvore.remover(new Obj(32));

        int totalnos=minhaArvore.contarNos();
        System.out.println("EXISTEM ["+totalnos+"] NÒS NA ARVORE CRIADA");

        minhaArvore.exibirFolhas();
        System.out.println("\n\n");

        minhaArvore.ordemDecrescente();
        System.out.println("\n\n");


        minhaArvore.exibirInOrdem();   // Percorre a árvore em ordem crescente: esquerda → raiz → direita
        minhaArvore.exibirPreOrdem();  // Percorre a árvore começando pela raiz: raiz → esquerda → direita
        minhaArvore.exibirPosOrdem();  // Percorre a árvore finalizando pela raiz: esquerda → direita → raiz
    }

}
