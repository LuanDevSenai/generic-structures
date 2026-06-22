package modelo;

import estruturas.Lista;

import java.util.Random;

/**
 * Baralho completo de 52 cartas com embaralhamento.
 */
public class Baralho {

    private final Lista<Carta> cartas;

    public Baralho() {
        this.cartas = new Lista<>();
        criarCartas();
    }

    private void criarCartas() {
        for (Naipe naipe : Naipe.values()) {
            for (int numero = 1; numero <= 13; numero++) {
                cartas.adicionar(new Carta(numero, naipe));
            }
        }
    }

    public void resetar() {
        cartas.limpar();
        criarCartas();
    }

    public void embaralhar() {
        if (cartas.vazia()) {
            resetar();
        }
        Random random = new Random();
        int total = cartas.tamanho();
        for (int i = total - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            Carta temp = cartas.obter(i);
            cartas.remover(i);
            cartas.adicionar(j, temp);
        }
    }

    public Carta retirarCarta() {
        if (cartas.vazia()) {
            return null;
        }
        return cartas.remover(0);
    }

    public boolean vazio() {
        return cartas.vazia();
    }

    public int tamanho() {
        return cartas.tamanho();
    }

    public Lista<Carta> getCartas() {
        return cartas;
    }
}
