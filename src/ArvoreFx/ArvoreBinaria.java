package ArvoreFx;

public class ArvoreBinaria {
    private BinNo raiz;

    public BinNo getRaiz() {
        return raiz;
    }

    public void inserir(int valor) {
        raiz = inserirRec(raiz, valor);
    }

    private BinNo inserirRec(BinNo atual, int valor) {
        if (atual == null) return new BinNo(valor);
        if (valor < atual.valor) {
            atual.esquerda = inserirRec(atual.esquerda, valor);
        } else {
            atual.direita = inserirRec(atual.direita, valor);
        }
        return atual;
    }

    public void remover(int valor) {
        raiz = removerRec(raiz, valor);
    }

    private BinNo removerRec(BinNo atual, int valor) {
        if (atual == null) return null;

        if (valor < atual.valor) {
            atual.esquerda = removerRec(atual.esquerda, valor);
        } else if (valor > atual.valor) {
            atual.direita = removerRec(atual.direita, valor);
        } else {
            if (atual.esquerda == null) return atual.direita;
            if (atual.direita == null) return atual.esquerda;

            BinNo sucessor = encontrarMenor(atual.direita);
            atual.valor = sucessor.valor;
            atual.direita = removerRec(atual.direita, sucessor.valor);
        }
        return atual;
    }

    private BinNo encontrarMenor(BinNo no) {
        while (no.esquerda != null) {
            no = no.esquerda;
        }
        return no;
    }
}