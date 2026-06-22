package jogo;

import estruturas.FilaCircular;
import estruturas.Lista;
import estruturas.Pilha;
import modelo.Baralho;
import modelo.Carta;
import modelo.Naipe;

/**
 * Estado completo da mesa de paciência Klondike.
 */
public class Mesa {

    public static final int NUM_COLUNAS = 7;
    public static final int NUM_FUNDACOES = 4;

    private final Lista<Carta>[] colunas;
    private final Pilha<Carta>[] fundacoes;
    private final FilaCircular<Carta> monte;
    private final Pilha<Carta> descarte;

    @SuppressWarnings("unchecked")
    public Mesa() {
        this.colunas = new Lista[NUM_COLUNAS];
        for (int i = 0; i < NUM_COLUNAS; i++) {
            colunas[i] = new Lista<>();
        }
        this.fundacoes = new Pilha[NUM_FUNDACOES];
        for (int i = 0; i < NUM_FUNDACOES; i++) {
            fundacoes[i] = new Pilha<>();
        }
        this.monte = new FilaCircular<>();
        this.descarte = new Pilha<>();
    }

    public void distribuir(Baralho baralho) {
        limpar();
        for (int col = 0; col < NUM_COLUNAS; col++) {
            for (int linha = 0; linha <= col; linha++) {
                Carta carta = baralho.retirarCarta();
                if (linha == col) {
                    carta.virar();
                }
                colunas[col].adicionar(carta);
            }
        }
        while (!baralho.vazio()) {
            monte.enfileirar(baralho.retirarCarta());
        }
    }

    public void limpar() {
        for (int i = 0; i < NUM_COLUNAS; i++) {
            colunas[i].limpar();
        }
        for (int i = 0; i < NUM_FUNDACOES; i++) {
            fundacoes[i].limpar();
        }
        monte.limpar();
        descarte.limpar();
    }

    public boolean comprarCarta() {
        if (!monte.vazia()) {
            Carta carta = monte.desenfileirar();
            carta.virar();
            descarte.empilhar(carta);
            return true;
        }
        if (!descarte.vazia()) {
            reciclarDescarteParaMonte();
            return true;
        }
        return false;
    }

    public boolean reciclarDescarteParaMonte() {
        if (descarte.vazia()) {
            return false;
        }
        Lista<Carta> temporaria = new Lista<>();
        while (!descarte.vazia()) {
            Carta carta = descarte.desempilhar();
            carta.ocultar();
            temporaria.adicionarInicio(carta);
        }
        for (Carta carta : temporaria) {
            monte.enfileirarNoFim(carta);
        }
        return true;
    }

    public boolean moverDescarteParaFundacao(int indiceFundacao) {
        if (descarte.vazia()) {
            return false;
        }
        Carta carta = descarte.topo();
        if (!RegrasMovimento.podeEmpilharNaFundacao(carta, topoFundacao(indiceFundacao))) {
            return false;
        }
        descarte.desempilhar();
        fundacoes[indiceFundacao].empilhar(carta);
        return true;
    }

    public boolean reciclarCartaDoDescarte() {
        if (descarte.vazia()) {
            return false;
        }
        Carta carta = descarte.desempilhar();
        carta.ocultar();
        monte.enfileirarNoFim(carta);
        return true;
    }

    public boolean moverDescarteParaColuna(int indiceColuna) {
        if (descarte.vazia()) {
            return false;
        }
        Carta carta = descarte.topo();
        Carta destino = topoColuna(indiceColuna);
        if (!RegrasMovimento.podeColocarNaColuna(carta, destino)) {
            return false;
        }
        descarte.desempilhar();
        colunas[indiceColuna].adicionar(carta);
        return true;
    }

    public boolean moverColunaParaFundacao(int indiceColuna, int indiceFundacao) {
        if (colunas[indiceColuna].vazia()) {
            return false;
        }
        int indice = colunas[indiceColuna].tamanho() - 1;
        if (RegrasMovimento.indiceInicioSequencia(colunas[indiceColuna], indice) != indice) {
            return false;
        }
        Carta carta = colunas[indiceColuna].obter(indice);
        if (!RegrasMovimento.podeEmpilharNaFundacao(carta, topoFundacao(indiceFundacao))) {
            return false;
        }
        colunas[indiceColuna].remover(indice);
        fundacoes[indiceFundacao].empilhar(carta);
        virarNovaCartaSuperior(indiceColuna);
        return true;
    }

    public boolean moverColunaParaColuna(int origem, int destino, int indiceOrigem) {
        if (origem == destino) {
            return false;
        }
        int inicio = RegrasMovimento.indiceInicioSequencia(colunas[origem], indiceOrigem);
        if (inicio < 0) {
            return false;
        }

        Carta cartaMovida = colunas[origem].obter(inicio);
        Carta topoDestino = topoColuna(destino);
        if (!RegrasMovimento.podeColocarNaColuna(cartaMovida, topoDestino)) {
            return false;
        }

        Lista<Carta> sequencia = extrairSequencia(origem, inicio);
        for (Carta carta : sequencia) {
            colunas[destino].adicionar(carta);
        }
        virarNovaCartaSuperior(origem);
        return true;
    }

    private Lista<Carta> extrairSequencia(int indiceColuna, int inicio) {
        Lista<Carta> sequencia = new Lista<>();
        int tamanho = colunas[indiceColuna].tamanho();
        for (int i = tamanho - 1; i >= inicio; i--) {
            sequencia.adicionarInicio(colunas[indiceColuna].remover(i));
        }
        return sequencia;
    }

    private void virarNovaCartaSuperior(int indiceColuna) {
        if (!colunas[indiceColuna].vazia()) {
            Carta novaTopo = colunas[indiceColuna].obter(colunas[indiceColuna].tamanho() - 1);
            if (!novaTopo.estaVirada()) {
                novaTopo.virar();
            }
        }
    }

    private Carta topoColuna(int indice) {
        if (colunas[indice].vazia()) {
            return null;
        }
        return colunas[indice].obter(colunas[indice].tamanho() - 1);
    }

    private Carta topoFundacao(int indice) {
        if (fundacoes[indice].vazia()) {
            return null;
        }
        return fundacoes[indice].topo();
    }

    public boolean venceu() {
        for (int i = 0; i < NUM_FUNDACOES; i++) {
            if (fundacoes[i].tamanho() != 13) {
                return false;
            }
        }
        return true;
    }

    public Lista<Carta> getColuna(int indice) {
        return colunas[indice];
    }

    public Pilha<Carta> getFundacao(int indice) {
        return fundacoes[indice];
    }

    public FilaCircular<Carta> getMonte() {
        return monte;
    }

    public Pilha<Carta> getDescarte() {
        return descarte;
    }
}
