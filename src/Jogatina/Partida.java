package Jogatina;
import Xadrez.posicaoXadrez;
import Xadrez.partidaXadrez;
import Xadrez.xadrezExcecao;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Partida {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        partidaXadrez partida = new partidaXadrez();

        while (true) {
            try {
                Interface.verTabuleiro(partida.getPecas());
                System.out.println();
                System.out.println("Turno: " + partida.getTurno());
                System.out.println("Aguardando jogador: " + partida.getJogadorAtual());

                System.out.print("Origem: ");
                posicaoXadrez origem = Interface.lerPosicaoXadrez(sc);

                boolean[][] movimentosPossiveis = partida.movimentosPossiveis(origem);
                System.out.println();
                Interface.verTabuleiro(partida.getPecas(), movimentosPossiveis);

                System.out.print("Destino: ");
                posicaoXadrez destino = Interface.lerPosicaoXadrez(sc);

                partida.performarMovimentoXadrez(origem, destino);

            } catch (xadrezExcecao | InputMismatchException e) {
                System.out.println(e.getMessage());
                System.out.println();
            }
        }
    }
}