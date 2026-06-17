package estruturas;

import java.util.EmptyStackException;

/**
 * Pilha genérica (LIFO).
 *
 * @param <T> tipo dos elementos armazenados
 */
public class Pilha<T> {

    private static class No<E> {
        E dado;
        No<E> proximo;

        No(E dado) {
            this.dado = dado;
        }
    }

    private No<T> topo;
    private int tamanho;

    public Pilha() {
        this.topo = null;
        this.tamanho = 0;
    }

    public void empilhar(T elemento) {
        No<T> novo = new No<>(elemento);
        novo.proximo = topo;
        topo = novo;
        tamanho++;
    }

    public T desempilhar() {
        if (vazia()) {
            throw new EmptyStackException();
        }
        T removido = topo.dado;
        topo = topo.proximo;
        tamanho--;
        return removido;
    }

    public T topo() {
        if (vazia()) {
            throw new EmptyStackException();
        }
        return topo.dado;
    }

    public boolean vazia() {
        return tamanho == 0;
    }

    public int tamanho() {
        return tamanho;
    }

    public void limpar() {
        topo = null;
        tamanho = 0;
    }
}
