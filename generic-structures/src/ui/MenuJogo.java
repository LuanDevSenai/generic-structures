package ui;

import jogo.Mesa;
import jogo.Movimento;
import jogo.movimentos.MovimentoColunaParaColuna;
import jogo.movimentos.MovimentoColunaParaPilha;
import jogo.movimentos.MovimentoFilaParaColuna;
import jogo.movimentos.MovimentoFilaParaFila;
import jogo.movimentos.MovimentoFilaParaPilha;

import java.util.Scanner;

/**
 * Menu de ações durante a partida.
 */
public class MenuJogo {

    private final Scanner scanner;

    public MenuJogo(Scanner scanner) {
        this.scanner = scanner;
    }

    public char exibir() {
        System.out.println("\n===== MENU DO JOGO =====");
        System.out.println("a. Mover carta do descarte para pilha final");
        System.out.println("b. Devolver carta do descarte ao monte");
        System.out.println("c. Mover carta do descarte para coluna");
        System.out.println("d. Mover carta da coluna para pilha final");
        System.out.println("e. Mover carta(s) de coluna para outra coluna");
        System.out.println("f. Reiniciar jogo");
        System.out.println("g. Ver estado atual");
        System.out.println("h. Comprar carta do monte");
        System.out.println("s. Voltar ao menu principal");
        System.out.print("Escolha: ");
        String entrada = scanner.nextLine().trim().toLowerCase();
        return entrada.isEmpty() ? ' ' : entrada.charAt(0);
    }

    public Movimento criarMovimento(char opcao, Mesa mesa) {
        return switch (opcao) {
            case 'a' -> new MovimentoFilaParaPilha(lerIndice("pilha final (1-4)", 1, Mesa.NUM_FUNDACOES) - 1);
            case 'b' -> new MovimentoFilaParaFila();
            case 'c' -> new MovimentoFilaParaColuna(lerIndice("coluna destino (1-7)", 1, Mesa.NUM_COLUNAS) - 1);
            case 'd' -> {
                int coluna = lerIndice("coluna origem (1-7)", 1, Mesa.NUM_COLUNAS) - 1;
                int pilha = lerIndice("pilha final (1-4)", 1, Mesa.NUM_FUNDACOES) - 1;
                yield new MovimentoColunaParaPilha(coluna, pilha);
            }
            case 'e' -> {
                int origem = lerIndice("coluna origem (1-7)", 1, Mesa.NUM_COLUNAS) - 1;
                int destino = lerIndice("coluna destino (1-7)", 1, Mesa.NUM_COLUNAS) - 1;
                int indice = lerIndiceCarta(origem, mesa);
                yield new MovimentoColunaParaColuna(origem, destino, indice);
            }
            default -> null;
        };
    }

    private int lerIndice(String nome, int min, int max) {
        while (true) {
            System.out.print("Informe " + nome + ": ");
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                if (valor >= min && valor <= max) {
                    return valor;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Valor inválido.");
        }
    }

    private int lerIndiceCarta(int coluna, Mesa mesa) {
        int tamanho = mesa.getColuna(coluna).tamanho();
        while (true) {
            System.out.print("Informe índice da carta na coluna (0-" + (tamanho - 1) + "): ");
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                if (valor >= 0 && valor < tamanho) {
                    return valor;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Índice inválido.");
        }
    }
}
