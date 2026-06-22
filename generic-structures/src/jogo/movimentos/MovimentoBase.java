package jogo.movimentos;

import jogo.Mesa;
import jogo.Movimento;

/**
 * Implementação base com validação antes da execução.
 */
public abstract class MovimentoBase implements Movimento {

    @Override
    public boolean executar(Mesa mesa) {
        if (!validar(mesa)) {
            return false;
        }
        return executarMovimento(mesa);
    }

    protected abstract boolean executarMovimento(Mesa mesa);
}
