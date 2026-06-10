package pecasXadrez;
import Tabuleiro.Tabuleiro;
import Xadrez.Cor;
import Xadrez.pecaXadrez;

public class Torre extends pecaXadrez {


    public Torre(Tabuleiro t, Cor c) {
        super(t, c);
    }

    @Override
    public String toString()
    {
        return "T";
    }
}
