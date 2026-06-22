package jogo;

/**
 * Contrato polimórfico para movimentos do jogo.
 */
public interface Movimento {

    boolean validar(Mesa mesa);

    boolean executar(Mesa mesa);

    String getDescricao();
}
