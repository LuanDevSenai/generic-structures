package ui;

import java.util.Scanner;

/**
 * Menu principal da aplicação.
 */
public class MenuPrincipal {

    private final Scanner scanner;

    public MenuPrincipal(Scanner scanner) {
        this.scanner = scanner;
    }

    public int exibir() {
        System.out.println("\n===== MENU PRINCIPAL =====");
        System.out.println("1. Embaralhar");
        System.out.println("2. Iniciar Jogo");
        System.out.println("3. Sair");
        System.out.print("Escolha: ");
        return lerOpcao(1, 3);
    }

    private int lerOpcao(int min, int max) {
        while (true) {
            try {
                int opcao = Integer.parseInt(scanner.nextLine().trim());
                if (opcao >= min && opcao <= max) {
                    return opcao;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.print("Opção inválida. Tente novamente: ");
        }
    }
}
