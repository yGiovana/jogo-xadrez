package Tabuleiro;
public class Peca {

    protected Posicao posicao;
    private Tabuleiro tabuleiro;

    public Peca(Tabuleiro t) {
        this.tabuleiro = t;
    }

    protected Tabuleiro getTabuleiro() {
        return tabuleiro;
    }
}