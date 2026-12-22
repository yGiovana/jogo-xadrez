package pecasXadrez;
import Tabuleiro.Posicao;
import Tabuleiro.Tabuleiro;
import Xadrez.Cor;
import Xadrez.pecaXadrez;

public class Rainha extends pecaXadrez {

    public Rainha(Tabuleiro t, Cor c) {
        super(t, c);
    }

    @Override
    public String toString() {
        return "D";
    }

    @Override
    public boolean[][] movimentosPossiveis() {
        boolean[][] mat = new boolean[getTabuleiro().getLinha()][getTabuleiro().getColuna()];

        Posicao p = new Posicao(0, 0);

        int[][] direcoes = {
                {-1, 0}, {1, 0}, {0, -1}, {0, 1},
                {-1, -1}, {-1, 1}, {1, -1}, {1, 1}
        };

        for (int[] d : direcoes) {
            p.setValores(posicao.getLinha() + d[0], posicao.getColuna() + d[1]);
            while (getTabuleiro().posicaoExiste(p) && !getTabuleiro().haUmaPeca(p)) {
                mat[p.getLinha()][p.getColuna()] = true;
                p.setValores(p.getLinha() + d[0], p.getColuna() + d[1]);
            }
            if (getTabuleiro().posicaoExiste(p) && existePecaAdversaria(p)) {
                mat[p.getLinha()][p.getColuna()] = true;
            }
        }

        return mat;
    }
}

