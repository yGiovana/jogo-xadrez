package pecasXadrez;
import Tabuleiro.Posicao;
import Tabuleiro.Tabuleiro;
import Xadrez.Cor;
import Xadrez.pecaXadrez;

public class Cavalo extends pecaXadrez {

    public Cavalo(Tabuleiro t, Cor c) {
        super(t, c);
    }

    @Override
    public String toString() {
        return "C";
    }

    private boolean podeMover(Posicao posicao) {
        pecaXadrez p = (pecaXadrez) getTabuleiro().peca(posicao);
        return p == null || p.getCor() != getCor();
    }

    @Override
    public boolean[][] movimentosPossiveis() {
        boolean[][] mat = new boolean[getTabuleiro().getLinha()][getTabuleiro().getColuna()];

        Posicao p = new Posicao(0, 0);

        int[][] saltos = {
                {-2, -1}, {-2, 1},
                {-1, -2}, {-1, 2},
                {1, -2}, {1, 2},
                {2, -1}, {2, 1}
        };

        for (int[] s : saltos) {
            p.setValores(posicao.getLinha() + s[0], posicao.getColuna() + s[1]);
            if (getTabuleiro().posicaoExiste(p) && podeMover(p)) {
                mat[p.getLinha()][p.getColuna()] = true;
            }
        }

        return mat;
    }
}

