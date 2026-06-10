package Xadrez;

import Tabuleiro.Tabuleiro;
import Tabuleiro.Posicao;
import pecasXadrez.Rei;
import pecasXadrez.Torre;

public class partidaXadrez {

    private Tabuleiro tabuleiro;

    public partidaXadrez() {
        tabuleiro = new Tabuleiro(8, 8);
        Iniciar();
    }

    public pecaXadrez[][] getPecas() {
        pecaXadrez[][] px = new pecaXadrez[tabuleiro.getLinha()][tabuleiro.getColuna()];

        for (int i = 0; i < tabuleiro.getLinha(); i++) {
            for (int j = 0; j < tabuleiro.getColuna(); j++) {
                px[i][j] = (pecaXadrez) tabuleiro.peca(i, j);
            }
        }

        return px;
    }

    private void Iniciar() {

        tabuleiro.colocarPeca(new Torre(tabuleiro, Cor.BRANCO), new Posicao(2, 1));
        tabuleiro.colocarPeca(new Rei(tabuleiro, Cor.BRANCO), new Posicao(0, 4));
        tabuleiro.colocarPeca(new Rei(tabuleiro, Cor.PRETO), new Posicao(7, 4));
    }
}