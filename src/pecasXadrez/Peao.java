package pecasXadrez;
import Tabuleiro.Posicao;
import Tabuleiro.Tabuleiro;
import Xadrez.Cor;
import Xadrez.pecaXadrez;

public class Peao extends pecaXadrez {

    public Peao(Tabuleiro t, Cor c) {
        super(t, c);
    }

    @Override
    public String toString() {
        return "P";
    }

    @Override
    public boolean[][] movimentosPossiveis() {
        boolean[][] mat = new boolean[getTabuleiro().getLinha()][getTabuleiro().getColuna()];

        Posicao p = new Posicao(0, 0);

        // branco anda para cima do tabuleiro; preto anda para baixo
        int direcao = getCor() == Cor.BRANCO ? -1 : 1;
        int linhaInicial = getCor() == Cor.BRANCO ? getTabuleiro().getLinha() - 2 : 1;

        // uma casa a frente
        p.setValores(posicao.getLinha() + direcao, posicao.getColuna());
        if (getTabuleiro().posicaoExiste(p) && !getTabuleiro().haUmaPeca(p)) {
            mat[p.getLinha()][p.getColuna()] = true;
        }

        // duas casas a frente, só a partir da posição inicial do peão
        Posicao p1 = new Posicao(posicao.getLinha() + direcao, posicao.getColuna());
        p.setValores(posicao.getLinha() + 2 * direcao, posicao.getColuna());
        if (posicao.getLinha() == linhaInicial
                && getTabuleiro().posicaoExiste(p1) && !getTabuleiro().haUmaPeca(p1)
                && getTabuleiro().posicaoExiste(p) && !getTabuleiro().haUmaPeca(p)) {
            mat[p.getLinha()][p.getColuna()] = true;
        }

        // captura na diagonal esquerda
        p.setValores(posicao.getLinha() + direcao, posicao.getColuna() - 1);
        if (getTabuleiro().posicaoExiste(p) && existePecaAdversaria(p)) {
            mat[p.getLinha()][p.getColuna()] = true;
        }

        // captura na diagonal direita
        p.setValores(posicao.getLinha() + direcao, posicao.getColuna() + 1);
        if (getTabuleiro().posicaoExiste(p) && existePecaAdversaria(p)) {
            mat[p.getLinha()][p.getColuna()] = true;
        }

        return mat;
    }
}


