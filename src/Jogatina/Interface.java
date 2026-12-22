package Jogatina;

import Xadrez.Cor;
import Xadrez.posicaoXadrez;
import Xadrez.pecaXadrez;
import Xadrez.xadrezExcecao;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Interface {

    public static posicaoXadrez lerPosicaoXadrez(Scanner sc) {
        String s = sc.nextLine().trim().toLowerCase();
        try {
            char coluna = s.charAt(0);
            int linha = Integer.parseInt(s.substring(1));
            return new posicaoXadrez(coluna, linha);
        } catch (xadrezExcecao e) {
            throw e;
        } catch (RuntimeException e) {
            throw new InputMismatchException("Erro lendo posição de xadrez.");
        }
    }

    public static void verTabuleiro(pecaXadrez[][] pecas) {
        verTabuleiro(pecas, new boolean[pecas.length][pecas.length]);
    }

    public static void verTabuleiro(pecaXadrez[][] pecas, boolean[][] movimentosPossiveis) {

        for (int i = 0; i < pecas.length; i++) {
            System.out.print((8 - i) + " ");

            for (int j = 0; j < pecas[i].length; j++) {
                imprimirPeca(pecas[i][j], movimentosPossiveis[i][j]);
            }

            System.out.println();
        }

        System.out.println("  a b c d e f g h");
    }

    private static void imprimirPeca(pecaXadrez peca, boolean movimentoPossivel) {

        if (movimentoPossivel) {
            System.out.print("* ");
        } else if (peca == null) {
            System.out.print("- ");
        } else {
            // brancas em maiúsculo, pretas em minúsculo
            String letra = peca.toString();
            System.out.print((peca.getCor() == Cor.BRANCO ? letra : letra.toLowerCase()) + " ");
        }
    }
}