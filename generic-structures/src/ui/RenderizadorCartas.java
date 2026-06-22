package ui;

import estruturas.Lista;
import estruturas.Pilha;
import jogo.Mesa;
import jogo.RegrasMovimento;
import modelo.Carta;
import modelo.Cor;
import modelo.Naipe;

/**
 * Renderização ASCII do tabuleiro e das cartas.
 */
public final class RenderizadorCartas {

    private static final String VERMELHO = "\u001B[31m";
    private static final String PRETO = "\u001B[30m";
    private static final String RESET = "\u001B[0m";

    private RenderizadorCartas() {
    }

    public static String renderizarCarta(Carta carta) {
        if (!carta.estaVirada()) {
            return renderizarCartaOculta();
        }

        String valor = carta.getValorExibicao();
        String naipe = carta.getNaipe().getSimbolo();
        String cor = carta.getCor() == Cor.VERMELHA ? VERMELHO : PRETO;
        String valorFormatado = formatarValor(valor);

        return cor + "┌─────┐" + RESET + "\n"
                + cor + "│" + valorFormatado + "   │" + RESET + "\n"
                + cor + "│  " + naipe + "  │" + RESET + "\n"
                + cor + "│   " + inverterValor(valorFormatado) + "│" + RESET + "\n"
                + cor + "└─────┘" + RESET;
    }

    public static String renderizarCartaCompacta(Carta carta) {
        if (!carta.estaVirada()) {
            return "[░░]";
        }
        String cor = carta.getCor() == Cor.VERMELHA ? VERMELHO : PRETO;
        return cor + "[" + carta.getValorExibicao() + carta.getNaipe().getSimbolo() + "]" + RESET;
    }

    public static String renderizarCartaOculta() {
        return "┌─────┐\n"
                + "│░░░░░│\n"
                + "│░░░░░│\n"
                + "│░░░░░│\n"
                + "└─────┘";
    }

    public static void exibirMesa(Mesa mesa) {
        System.out.println("\n========== ESTADO DO JOGO ==========");
        exibirFundacoes(mesa);
        exibirMonteEDescarte(mesa);
        exibirColunas(mesa);
        System.out.println("====================================\n");
    }

    private static void exibirFundacoes(Mesa mesa) {
        System.out.println("Pilhas finais:");
        for (int i = 0; i < Mesa.NUM_FUNDACOES; i++) {
            Naipe naipe = RegrasMovimento.naipeDaFundacao(i);
            Pilha<Carta> pilha = mesa.getFundacao(i);
            String topo = pilha.vazia() ? "--" : pilha.topo().toString();
            System.out.println("  " + naipe.getSimbolo() + ": " + topo);
        }
    }

    private static void exibirMonteEDescarte(Mesa mesa) {
        int monte = mesa.getMonte().tamanho();
        String descarte = mesa.getDescarte().vazia() ? "vazio" : mesa.getDescarte().topo().toString();
        System.out.println("Monte: " + monte + " cartas | Descarte: " + descarte);
    }

    private static void exibirColunas(Mesa mesa) {
        System.out.println("\nColunas da mesa:");
        for (int col = 0; col < Mesa.NUM_COLUNAS; col++) {
            Lista<Carta> coluna = mesa.getColuna(col);
            System.out.print("Col" + (col + 1) + ": ");
            if (coluna.vazia()) {
                System.out.println("(vazia)");
                continue;
            }
            for (int i = 0; i < coluna.tamanho(); i++) {
                if (i > 0) {
                    System.out.print(" -> ");
                }
                System.out.print(renderizarCartaCompacta(coluna.obter(i)));
            }
            System.out.println();
        }
    }

    public static void exibirCartaDetalhada(Carta carta) {
        System.out.println(renderizarCarta(carta));
    }

    private static String formatarValor(String valor) {
        return valor.length() == 1 ? valor + " " : valor;
    }

    private static String inverterValor(String valor) {
        return valor.trim();
    }
}
