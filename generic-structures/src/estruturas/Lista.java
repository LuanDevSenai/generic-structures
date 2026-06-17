package estruturas;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Lista genérica encadeada.
 *
 * @param <T> tipo dos elementos armazenados
 */
public class Lista<T> implements Iterable<T> {

    private static class No<E> {
        E dado;
        No<E> proximo;

        No(E dado) {
            this.dado = dado;
        }
    }

    private No<T> cabeca;
    private int tamanho;

    public Lista() {
        this.cabeca = null;
        this.tamanho = 0;
    }

    public void adicionar(T elemento) {
        No<T> novo = new No<>(elemento);
        if (vazia()) {
            cabeca = novo;
        } else {
            No<T> atual = cabeca;
            while (atual.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = novo;
        }
        tamanho++;
    }

    public void adicionarInicio(T elemento) {
        No<T> novo = new No<>(elemento);
        novo.proximo = cabeca;
        cabeca = novo;
        tamanho++;
    }

    public void adicionar(int indice, T elemento) {
        validarIndiceInsercao(indice);
        if (indice == 0) {
            adicionarInicio(elemento);
            return;
        }
        No<T> anterior = obterNo(indice - 1);
        No<T> novo = new No<>(elemento);
        novo.proximo = anterior.proximo;
        anterior.proximo = novo;
        tamanho++;
    }

    public T remover(int indice) {
        validarIndice(indice);
        if (indice == 0) {
            T removido = cabeca.dado;
            cabeca = cabeca.proximo;
            tamanho--;
            return removido;
        }
        No<T> anterior = obterNo(indice - 1);
        T removido = anterior.proximo.dado;
        anterior.proximo = anterior.proximo.proximo;
        tamanho--;
        return removido;
    }

    public T obter(int indice) {
        validarIndice(indice);
        return obterNo(indice).dado;
    }

    public boolean contem(T elemento) {
        No<T> atual = cabeca;
        while (atual != null) {
            if (elemento == null ? atual.dado == null : elemento.equals(atual.dado)) {
                return true;
            }
            atual = atual.proximo;
        }
        return false;
    }

    public boolean vazia() {
        return tamanho == 0;
    }

    public int tamanho() {
        return tamanho;
    }

    public void limpar() {
        cabeca = null;
        tamanho = 0;
    }

    private No<T> obterNo(int indice) {
        No<T> atual = cabeca;
        for (int i = 0; i < indice; i++) {
            atual = atual.proximo;
        }
        return atual;
    }

    private void validarIndice(int indice) {
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException("Índice inválido: " + indice);
        }
    }

    private void validarIndiceInsercao(int indice) {
        if (indice < 0 || indice > tamanho) {
            throw new IndexOutOfBoundsException("Índice inválido: " + indice);
        }
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private No<T> atual = cabeca;

            @Override
            public boolean hasNext() {
                return atual != null;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                T dado = atual.dado;
                atual = atual.proximo;
                return dado;
            }
        };
    }
}
