package jogo.movimentos;

import jogo.Mesa;

/**
 * Opção d: mover carta da coluna para pilha final.
 */
public class MovimentoColunaParaPilha extends MovimentoBase {

    private final int indiceColuna;
    private final int indiceFundacao;

    public MovimentoColunaParaPilha(int indiceColuna, int indiceFundacao) {
        this.indiceColuna = indiceColuna;
        this.indiceFundacao = indiceFundacao;
    }

    @Override
    public boolean validar(Mesa mesa) {
        return indiceColuna >= 0
                && indiceColuna < Mesa.NUM_COLUNAS
                && indiceFundacao >= 0
                && indiceFundacao < Mesa.NUM_FUNDACOES
                && !mesa.getColuna(indiceColuna).vazia();
    }

    @Override
    protected boolean executarMovimento(Mesa mesa) {
        return mesa.moverColunaParaFundacao(indiceColuna, indiceFundacao);
    }

    @Override
    public String getDescricao() {
        return "Mover carta da coluna " + (indiceColuna + 1) + " para pilha final " + (indiceFundacao + 1);
    }
}
