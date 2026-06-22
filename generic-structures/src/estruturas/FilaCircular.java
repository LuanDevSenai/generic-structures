package estruturas;

import java.util.NoSuchElementException;

/**
 * Fila circular genérica (FIFO com reaproveitamento de espaço).
 *
 * @param <T> tipo dos elementos armazenados
 */
public class FilaCircular<T> {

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

    public FilaCircular() {
        this.inicio = null;
        this.fim = null;
        this.tamanho = 0;
    }

    public void enfileirar(T elemento) {
        No<T> novo = new No<>(elemento);
        if (vazia()) {
            inicio = novo;
            fim = novo;
            fim.proximo = inicio;
        } else {
            fim.proximo = novo;
            fim = novo;
            fim.proximo = inicio;
        }
        tamanho++;
    }

    public T desenfileirar() {
        if (vazia()) {
            throw new NoSuchElementException("Fila circular vazia.");
        }
        T removido = inicio.dado;
        if (tamanho == 1) {
            inicio = null;
            fim = null;
        } else {
            inicio = inicio.proximo;
            fim.proximo = inicio;
        }
        tamanho--;
        return removido;
    }

    public T frente() {
        if (vazia()) {
            throw new NoSuchElementException("Fila circular vazia.");
        }
        return inicio.dado;
    }

    public void enfileirarNoFim(T elemento) {
        enfileirar(elemento);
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
