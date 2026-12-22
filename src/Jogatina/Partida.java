package Jogatina;
import Xadrez.Cor;
import Xadrez.posicaoXadrez;
import Xadrez.partidaXadrez;
import Xadrez.xadrezExcecao;

import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Partida {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        partidaXadrez partida = new partidaXadrez();

        System.out.println("Brancas em MAIÚSCULO, pretas em minúsculo. Exemplo de posição: e2");
        System.out.println();

        while (!partida.isXequeMate() && !partida.isEmpate()) {
            try {
                Interface.verTabuleiro(partida.getPecas());
                System.out.println();
                System.out.println("Turno: " + partida.getTurno());
                System.out.println("Aguardando jogador: " + partida.getJogadorAtual());

                if (partida.isXeque()) {
                    System.out.println("XEQUE!");
                }

                System.out.print("Origem: ");
                posicaoXadrez origem = Interface.lerPosicaoXadrez(sc);

                boolean[][] movimentosPossiveis = partida.movimentosPossiveis(origem);
                System.out.println();
                Interface.verTabuleiro(partida.getPecas(), movimentosPossiveis);

                System.out.print("Destino: ");
                posicaoXadrez destino = Interface.lerPosicaoXadrez(sc);

                if (partida.ehPromocao(origem, destino)) {
                    char promocao = Interface.lerPecaPromocao(sc);
                    partida.performarMovimentoXadrez(origem, destino, promocao);
                } else {
                    partida.performarMovimentoXadrez(origem, destino);
                }

            } catch (xadrezExcecao | InputMismatchException e) {
                System.out.println(e.getMessage());
                System.out.println();
            } catch (NoSuchElementException e) {
                // a entrada foi encerrada (Ctrl+D)
                System.out.println();
                System.out.println("Partida encerrada.");
                return;
            }
        }

        Interface.verTabuleiro(partida.getPecas());
        System.out.println();
        if (partida.isXequeMate()) {
            Cor vencedor = partida.getJogadorAtual() == Cor.BRANCO ? Cor.PRETO : Cor.BRANCO;
            System.out.println("XEQUE-MATE! Vencedor: " + vencedor);
        } else {
            System.out.println("Empate por afogamento.");
        }
    }
}