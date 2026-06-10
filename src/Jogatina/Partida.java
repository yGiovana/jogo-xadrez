package Jogatina;
import Tabuleiro.Posicao;
import Tabuleiro.Tabuleiro;
import Xadrez.partidaXadrez;

public class Partida {
    public static void main(String[] args) {

        Posicao posicao = new Posicao(1, 2);
        System.out.println(posicao);

        Tabuleiro tabuleiro = new Tabuleiro(4,4);
        System.out.println(tabuleiro);

        partidaXadrez partidaXadrez = new partidaXadrez();
        Interface.verTabuleiro(partidaXadrez.getPecas());
    }

}