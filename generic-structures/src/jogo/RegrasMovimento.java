package jogo;

import modelo.Carta;
import modelo.Cor;
import modelo.Naipe;

/**
 * Regras de movimentação do jogo de paciência.
 */
public final class RegrasMovimento {

    private RegrasMovimento() {
    }

    public static boolean podeEmpilharNaFundacao(Carta origem, Carta destino) {
        if (origem == null || !origem.estaVirada()) {
            return false;
        }
        if (destino == null) {
            return origem.getNumero() == 1;
        }
        return origem.getNaipe() == destino.getNaipe()
                && origem.getNumero() == destino.getNumero() + 1;
    }

    public static boolean podeColocarNaColuna(Carta origem, Carta destino) {
        if (origem == null || !origem.estaVirada()) {
            return false;
        }
        if (destino == null) {
            return origem.getNumero() == 13;
        }
        return origem.getCor() != destino.getCor()
                && origem.getNumero() == destino.getNumero() - 1;
    }

    public static boolean sequenciaValida(Carta superior, Carta inferior) {
        if (superior == null || inferior == null) {
            return false;
        }
        if (!superior.estaVirada() || !inferior.estaVirada()) {
            return false;
        }
        return superior.getCor() != inferior.getCor()
                && superior.getNumero() == inferior.getNumero() - 1;
    }

    public static int indiceInicioSequencia(estruturas.Lista<Carta> coluna, int indice) {
        if (coluna.vazia() || indice < 0 || indice >= coluna.tamanho()) {
            return -1;
        }
        if (!coluna.obter(indice).estaVirada()) {
            return -1;
        }
        int inicio = indice;
        while (inicio > 0) {
            Carta atual = coluna.obter(inicio);
            Carta anterior = coluna.obter(inicio - 1);
            if (!anterior.estaVirada() || !sequenciaValida(atual, anterior)) {
                break;
            }
            inicio--;
        }
        return inicio;
    }

    public static Naipe naipeDaFundacao(int indice) {
        return switch (indice) {
            case 0 -> Naipe.COPAS;
            case 1 -> Naipe.OUROS;
            case 2 -> Naipe.ESPADAS;
            case 3 -> Naipe.PAUS;
            default -> null;
        };
    }

    public static int indiceFundacao(Naipe naipe) {
        return switch (naipe) {
            case COPAS -> 0;
            case OUROS -> 1;
            case ESPADAS -> 2;
            case PAUS -> 3;
        };
    }

    public static String nomeCor(Cor cor) {
        return cor == Cor.VERMELHA ? "vermelha" : "preta";
    }
}
