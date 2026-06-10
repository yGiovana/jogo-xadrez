package pecasXadrez;

import Tabuleiro.Tabuleiro;
import Xadrez.Cor;
import Xadrez.pecaXadrez;

public class Rei extends pecaXadrez {

    public Rei(Tabuleiro t, Cor c) {
        super(t, c);
    }

    @Override
    public String toString()
    {
        return "R";
    }
}
