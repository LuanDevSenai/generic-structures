package jogo;

import modelo.Baralho;
import ui.MenuJogo;
import ui.MenuPrincipal;
import ui.RenderizadorCartas;

import java.util.Scanner;

/**
 * Orquestra o fluxo completo do jogo de paciência.
 */
public class JogoPaciencia {

    private final Scanner scanner;
    private final MenuPrincipal menuPrincipal;
    private final MenuJogo menuJogo;
    private final Baralho baralho;
    private Mesa mesa;
    private boolean jogoAtivo;

    public JogoPaciencia() {
        this.scanner = new Scanner(System.in);
        this.menuPrincipal = new MenuPrincipal(scanner);
        this.menuJogo = new MenuJogo(scanner);
        this.baralho = new Baralho();
        this.mesa = new Mesa();
        this.jogoAtivo = false;
    }

    public void executar() {
        boolean executando = true;
        while (executando) {
            int opcao = menuPrincipal.exibir();
            switch (opcao) {
                case 1 -> embaralhar();
                case 2 -> iniciarJogo();
                case 3 -> executando = false;
                default -> System.out.println("Opção inválida.");
            }
        }
        System.out.println("Até logo!");
    }

    private void embaralhar() {
        baralho.embaralhar();
        System.out.println("Baralho embaralhado com sucesso!");
    }

    private void iniciarJogo() {
        baralho.resetar();
        baralho.embaralhar();
        mesa = new Mesa();
        mesa.distribuir(baralho);
        jogoAtivo = true;
        System.out.println("Jogo iniciado!");
        RenderizadorCartas.exibirMesa(mesa);
        loopJogo();
    }

    private void loopJogo() {
        while (jogoAtivo) {
            if (mesa.venceu()) {
                System.out.println("Parabéns! Você venceu!");
                RenderizadorCartas.exibirMesa(mesa);
                jogoAtivo = false;
                return;
            }

            char opcao = menuJogo.exibir();
            switch (opcao) {
                case 'a', 'b', 'c', 'd', 'e' -> executarMovimento(opcao);
                case 'f' -> reiniciarJogo();
                case 'g' -> RenderizadorCartas.exibirMesa(mesa);
                case 'h' -> comprarCarta();
                case 's' -> {
                    jogoAtivo = false;
                    System.out.println("Retornando ao menu principal...");
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private void executarMovimento(char opcao) {
        Movimento movimento = menuJogo.criarMovimento(opcao, mesa);
        if (movimento == null) {
            System.out.println("Movimento não configurado.");
            return;
        }
        if (movimento.executar(mesa)) {
            System.out.println("Movimento realizado: " + movimento.getDescricao());
            RenderizadorCartas.exibirMesa(mesa);
        } else {
            System.out.println("Movimento inválido.");
        }
    }

    private void reiniciarJogo() {
        baralho.resetar();
        baralho.embaralhar();
        mesa = new Mesa();
        mesa.distribuir(baralho);
        System.out.println("Jogo reiniciado!");
        RenderizadorCartas.exibirMesa(mesa);
    }

    private void comprarCarta() {
        if (mesa.comprarCarta()) {
            System.out.println("Carta comprada do monte.");
            RenderizadorCartas.exibirMesa(mesa);
        } else {
            System.out.println("Não há cartas para comprar.");
        }
    }
}
