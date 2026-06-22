package jogo.movimentos;

import jogo.Mesa;

/**
 * Opção c: mover carta do descarte para coluna.
 */
public class MovimentoFilaParaColuna extends MovimentoBase {

    private final int indiceColuna;

    public MovimentoFilaParaColuna(int indiceColuna) {
        this.indiceColuna = indiceColuna;
    }

    @Override
    public boolean validar(Mesa mesa) {
        return indiceColuna >= 0
                && indiceColuna < Mesa.NUM_COLUNAS
                && !mesa.getDescarte().vazia();
    }

    @Override
    protected boolean executarMovimento(Mesa mesa) {
        return mesa.moverDescarteParaColuna(indiceColuna);
    }

    @Override
    public String getDescricao() {
        return "Mover carta do descarte para coluna " + (indiceColuna + 1);
    }
}
