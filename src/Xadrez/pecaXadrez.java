package Xadrez;

// Classe representando as peças de xadres

import Tabuleiro.Peca;
import Tabuleiro.Tabuleiro;

public class pecaXadrez extends Peca {

    private Cor cor;

    public pecaXadrez(Tabuleiro t, Cor c) {
        super(t);
        this.cor = c;
    }

    public Cor getCor() {
        return cor;
    }
}
