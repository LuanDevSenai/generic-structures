package jogo.movimentos;

import jogo.Mesa;

/**
 * Opção a: mover carta do descarte para pilha final.
 */
public class MovimentoFilaParaPilha extends MovimentoBase {

    private final int indiceFundacao;

    public MovimentoFilaParaPilha(int indiceFundacao) {
        this.indiceFundacao = indiceFundacao;
    }

    @Override
    public boolean validar(Mesa mesa) {
        return indiceFundacao >= 0
                && indiceFundacao < Mesa.NUM_FUNDACOES
                && !mesa.getDescarte().vazia();
    }

    @Override
    protected boolean executarMovimento(Mesa mesa) {
        return mesa.moverDescarteParaFundacao(indiceFundacao);
    }

    @Override
    public String getDescricao() {
        return "Mover carta do descarte para pilha final " + (indiceFundacao + 1);
    }
}
