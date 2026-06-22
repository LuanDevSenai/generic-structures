package modelo;

/**
 * Naipes do baralho com cor associada.
 */
public enum Naipe {
    COPAS("♥", Cor.VERMELHA),
    OUROS("♦", Cor.VERMELHA),
    ESPADAS("♠", Cor.PRETA),
    PAUS("♣", Cor.PRETA);

    private final String simbolo;
    private final Cor cor;

    Naipe(String simbolo, Cor cor) {
        this.simbolo = simbolo;
        this.cor = cor;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public Cor obterCor() {
        return cor;
    }
}
