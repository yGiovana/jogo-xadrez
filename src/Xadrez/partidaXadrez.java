package Xadrez;
import Tabuleiro.Peca;
import Tabuleiro.Posicao;
import Tabuleiro.Tabuleiro;
import pecasXadrez.Rei;
import pecasXadrez.Torre;

public class partidaXadrez {

    private int turno;
    private Cor jogadorAtual;
    private Tabuleiro tabuleiro;

    public partidaXadrez() {
        tabuleiro = new Tabuleiro(8, 8);
        turno = 1;
        jogadorAtual = Cor.BRANCO;
        Iniciar();
    }

    public int getTurno() {
        return turno;
    }

    public Cor getJogadorAtual() {
        return jogadorAtual;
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

    // devolve a matriz de movimentos possíveis pra peça na posição de origem informada
    public boolean[][] movimentosPossiveis(posicaoXadrez posicaoOrigem) {
        Posicao posicao = posicaoOrigem.toPosicao();
        validarPosicaoDeOrigem(posicao);
        return ((pecaXadrez) tabuleiro.peca(posicao)).movimentosPossiveis();
    }

    // executa a jogada (origem -> destino), troca o turno e devolve a peça capturada (ou null)
    public pecaXadrez performarMovimentoXadrez(posicaoXadrez posicaoOrigem, posicaoXadrez posicaoDestino) {
        Posicao origem = posicaoOrigem.toPosicao();
        Posicao destino = posicaoDestino.toPosicao();

        validarPosicaoDeOrigem(origem);
        validarPosicaoDeDestino(origem, destino);

        Peca pecaCapturada = fazerMovimento(origem, destino);

        trocarTurno();

        return (pecaXadrez) pecaCapturada;
    }

    private Peca fazerMovimento(Posicao origem, Posicao destino) {
        Peca p = tabuleiro.removerPeca(origem);
        Peca pecaCapturada = tabuleiro.removerPeca(destino);
        tabuleiro.colocarPeca(p, destino);
        return pecaCapturada;
    }

    private void validarPosicaoDeOrigem(Posicao posicao) {
        if (!tabuleiro.haUmaPeca(posicao)) {
            throw new xadrezExcecao("Não existe peça na posição de origem.");
        }
        if (jogadorAtual != ((pecaXadrez) tabuleiro.peca(posicao)).getCor()) {
            throw new xadrezExcecao("A peça escolhida não é sua.");
        }
        if (!((pecaXadrez) tabuleiro.peca(posicao)).existeMovimentoPossivel()) {
            throw new xadrezExcecao("Não há movimentos possíveis para a peça escolhida.");
        }
    }

    private void validarPosicaoDeDestino(Posicao origem, Posicao destino) {
        if (!((pecaXadrez) tabuleiro.peca(origem)).movimentoPossivel(destino)) {
            throw new xadrezExcecao("A peça escolhida não pode se mover para a posição de destino.");
        }
    }

    private void trocarTurno() {
        turno++;
        jogadorAtual = (jogadorAtual == Cor.BRANCO) ? Cor.PRETO : Cor.BRANCO;
    }

    private void colocarNovaPeca(char coluna, int linha, pecaXadrez peca) {
        tabuleiro.colocarPeca(peca, new posicaoXadrez(coluna, linha).toPosicao());
    }

    private void Iniciar() {
        colocarNovaPeca('b', 2, new Torre(tabuleiro, Cor.BRANCO));
        colocarNovaPeca('e', 1, new Rei(tabuleiro, Cor.BRANCO));
        colocarNovaPeca('e', 8, new Rei(tabuleiro, Cor.PRETO));
    }
}