package estruturas;

import java.util.NoSuchElementException;

/**
 * Fila genérica (FIFO).
 *
 * @param <T> tipo dos elementos armazenados
 */
public class Fila<T> {

    private static class No<E> {
        E dado;
        No<E> proximo;

        No(E dado) {
            this.dado = dado;
        }
    }

    private No<T> inicio;
    private No<T> fim;
    private int tamanho;

    public Fila() {
        this.inicio = null;
        this.fim = null;
        this.tamanho = 0;
    }

    public void enfileirar(T elemento) {
        No<T> novo = new No<>(elemento);
        if (vazia()) {
            inicio = novo;
        } else {
            fim.proximo = novo;
        }
        fim = novo;
        tamanho++;
    }

    public T desenfileirar() {
        if (vazia()) {
            throw new NoSuchElementException("Fila vazia.");
        }
        T removido = inicio.dado;
        inicio = inicio.proximo;
        if (inicio == null) {
            fim = null;
        }
        tamanho--;
        return removido;
    }

    public T frente() {
        if (vazia()) {
            throw new NoSuchElementException("Fila vazia.");
        }
        return inicio.dado;
    }

    public boolean vazia() {
        return tamanho == 0;
    }

    public int tamanho() {
        return tamanho;
    }

    public void limpar() {
        inicio = null;
        fim = null;
        tamanho = 0;
    }
}
