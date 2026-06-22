package jogo.movimentos;

import jogo.Mesa;

/**
 * Opção b: devolver carta do descarte ao fim do monte.
 */
public class MovimentoFilaParaFila extends MovimentoBase {

    @Override
    public boolean validar(Mesa mesa) {
        return !mesa.getDescarte().vazia();
    }

    @Override
    protected boolean executarMovimento(Mesa mesa) {
        return mesa.reciclarCartaDoDescarte();
    }

    @Override
    public String getDescricao() {
        return "Devolver carta do descarte ao monte";
    }
}
