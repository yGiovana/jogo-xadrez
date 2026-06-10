package Tabuleiro;

//Peças do xadrez

public class Peca {

    protected Posicao posicao;
    private Tabuleiro tabuleiro;

    public Peca(Tabuleiro t) {
        this.tabuleiro = t;
    }

    private Tabuleiro getTabuleiro() {
        return tabuleiro;
    }
}
