package modelo;

import ui.ElementoExibivel;
import ui.RenderizadorCartas;

/**
 * Representa uma carta do baralho.
 */
public class Carta extends ElementoExibivel {

    private final int numero;
    private final Naipe naipe;
    private final Cor cor;
    private boolean visivel;

    public Carta(int numero, Naipe naipe) {
        if (numero < 1 || numero > 13) {
            throw new IllegalArgumentException("Número inválido: " + numero);
        }
        this.numero = numero;
        this.naipe = naipe;
        this.cor = naipe.obterCor();
        this.visivel = false;
    }

    public int getNumero() {
        return numero;
    }

    public Naipe getNaipe() {
        return naipe;
    }

    public Cor getCor() {
        return cor;
    }

    public boolean estaVirada() {
        return visivel;
    }

    public void virar() {
        this.visivel = true;
    }

    public void ocultar() {
        this.visivel = false;
    }

    public String getValorExibicao() {
        return switch (numero) {
            case 1 -> "A";
            case 11 -> "J";
            case 12 -> "Q";
            case 13 -> "K";
            default -> String.valueOf(numero);
        };
    }

    @Override
    public String renderizar() {
        return RenderizadorCartas.renderizarCarta(this);
    }

    @Override
    public String toString() {
        if (!visivel) {
            return "[?]";
        }
        return getValorExibicao() + naipe.getSimbolo();
    }
}
