package Xadrez;
import Tabuleiro.Peca;
import Tabuleiro.Posicao;
import Tabuleiro.Tabuleiro;

public abstract class pecaXadrez extends Peca {

    private Cor cor;
    private int quantidadeMovimentos;

    public pecaXadrez(Tabuleiro t, Cor c) {
        super(t);
        this.cor = c;
    }

    public Cor getCor() {
        return cor;
    }

    // o roque só vale para rei e torre que ainda não se moveram
    boolean jaMoveu() {
        return quantidadeMovimentos > 0;
    }

    void aumentarMovimentos() {
        quantidadeMovimentos++;
    }

    void diminuirMovimentos() {
        quantidadeMovimentos--;
    }

    public abstract boolean[][] movimentosPossiveis();

    public boolean movimentoPossivel(Posicao posicao) {
        return movimentosPossiveis()[posicao.getLinha()][posicao.getColuna()];
    }

    public boolean existeMovimentoPossivel() {
        boolean[][] mat = movimentosPossiveis();

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                if (mat[i][j]) {
                    return true;
                }
            }
        }

        return false;
    }

    protected boolean existePecaAdversaria(Posicao posicao) {
        pecaXadrez p = (pecaXadrez) getTabuleiro().peca(posicao);
        return p != null && p.getCor() != cor;
    }
}