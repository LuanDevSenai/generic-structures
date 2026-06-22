package jogo.movimentos;

import jogo.Mesa;
import jogo.RegrasMovimento;

/**
 * Opção e: mover sequência de coluna para outra coluna.
 */
public class MovimentoColunaParaColuna extends MovimentoBase {

    private final int indiceOrigem;
    private final int indiceDestino;
    private final int indiceCarta;

    public MovimentoColunaParaColuna(int indiceOrigem, int indiceDestino, int indiceCarta) {
        this.indiceOrigem = indiceOrigem;
        this.indiceDestino = indiceDestino;
        this.indiceCarta = indiceCarta;
    }

    @Override
    public boolean validar(Mesa mesa) {
        if (indiceOrigem < 0 || indiceOrigem >= Mesa.NUM_COLUNAS) {
            return false;
        }
        if (indiceDestino < 0 || indiceDestino >= Mesa.NUM_COLUNAS) {
            return false;
        }
        if (indiceOrigem == indiceDestino) {
            return false;
        }
        if (mesa.getColuna(indiceOrigem).vazia()) {
            return false;
        }
        if (indiceCarta < 0 || indiceCarta >= mesa.getColuna(indiceOrigem).tamanho()) {
            return false;
        }
        return RegrasMovimento.indiceInicioSequencia(mesa.getColuna(indiceOrigem), indiceCarta) >= 0;
    }

    @Override
    protected boolean executarMovimento(Mesa mesa) {
        return mesa.moverColunaParaColuna(indiceOrigem, indiceDestino, indiceCarta);
    }

    @Override
    public String getDescricao() {
        return "Mover sequência da coluna " + (indiceOrigem + 1) + " para coluna " + (indiceDestino + 1);
    }
}
