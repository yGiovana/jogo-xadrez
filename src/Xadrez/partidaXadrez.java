package Xadrez;

import Tabuleiro.Tabuleiro;

public class partidaXadrez {

    private Tabuleiro tabuleiro;

    public partidaXadrez() {
        tabuleiro = new Tabuleiro(8,8);

    }

    public pecaXadrez [][] getPecas() {
        pecaXadrez [][] px = new pecaXadrez [tabuleiro.getLinha()][tabuleiro.getColuna()];

        for (int i = 0; i < tabuleiro.getLinha(); i++) {

            for (int j = 0; j < tabuleiro.getColuna(); j++) {

                px[i][j] = (pecaXadrez) tabuleiro.peca(i,j);

            }
        }

        return px;
    }

}
