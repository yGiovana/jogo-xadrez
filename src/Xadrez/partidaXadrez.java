package Xadrez;
import Tabuleiro.Peca;
import Tabuleiro.Posicao;
import Tabuleiro.Tabuleiro;
import pecasXadrez.Bispo;
import pecasXadrez.Cavalo;
import pecasXadrez.Peao;
import pecasXadrez.Rainha;
import pecasXadrez.Rei;
import pecasXadrez.Torre;

public class partidaXadrez {

    private int turno;
    private Cor jogadorAtual;
    private Tabuleiro tabuleiro;
    private boolean xeque;
    private boolean xequeMate;
    private boolean empate;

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

    public boolean isXeque() {
        return xeque;
    }

    public boolean isXequeMate() {
        return xequeMate;
    }

    // empate por afogamento: o jogador não está em xeque, mas não tem jogada
    public boolean isEmpate() {
        return empate;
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
        return movimentosLegais(posicao);
    }

    // executa a jogada (origem -> destino), troca o turno e devolve a peça capturada (ou null)
    public pecaXadrez performarMovimentoXadrez(posicaoXadrez posicaoOrigem, posicaoXadrez posicaoDestino) {
        Posicao origem = posicaoOrigem.toPosicao();
        Posicao destino = posicaoDestino.toPosicao();

        validarPosicaoDeOrigem(origem);
        validarPosicaoDeDestino(origem, destino);

        Peca pecaCapturada = fazerMovimento(origem, destino);
        promoverPeao(destino);

        trocarTurno();
        atualizarSituacao();

        return (pecaXadrez) pecaCapturada;
    }

    private Peca fazerMovimento(Posicao origem, Posicao destino) {
        Peca p = tabuleiro.removerPeca(origem);
        Peca pecaCapturada = tabuleiro.removerPeca(destino);
        tabuleiro.colocarPeca(p, destino);
        return pecaCapturada;
    }

    private void desfazerMovimento(Posicao origem, Posicao destino, Peca pecaCapturada) {
        Peca p = tabuleiro.removerPeca(destino);
        tabuleiro.colocarPeca(p, origem);
        if (pecaCapturada != null) {
            tabuleiro.colocarPeca(pecaCapturada, destino);
        }
    }

    // tira dos movimentos da peça aqueles que deixariam o próprio rei em xeque
    private boolean[][] movimentosLegais(Posicao origem) {
        pecaXadrez peca = (pecaXadrez) tabuleiro.peca(origem);
        boolean[][] mat = peca.movimentosPossiveis();

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                if (mat[i][j]) {
                    Posicao destino = new Posicao(i, j);
                    Peca pecaCapturada = fazerMovimento(origem, destino);
                    mat[i][j] = !estaEmXeque(peca.getCor());
                    desfazerMovimento(origem, destino, pecaCapturada);
                }
            }
        }

        return mat;
    }

    private boolean temMovimentoLegal(Posicao origem) {
        for (boolean[] linha : movimentosLegais(origem)) {
            for (boolean possivel : linha) {
                if (possivel) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean estaEmXeque(Cor cor) {
        Posicao rei = posicaoDoRei(cor);

        for (int i = 0; i < tabuleiro.getLinha(); i++) {
            for (int j = 0; j < tabuleiro.getColuna(); j++) {
                pecaXadrez p = (pecaXadrez) tabuleiro.peca(i, j);
                if (p != null && p.getCor() != cor && p.movimentoPossivel(rei)) {
                    return true;
                }
            }
        }

        return false;
    }

    private Posicao posicaoDoRei(Cor cor) {
        for (int i = 0; i < tabuleiro.getLinha(); i++) {
            for (int j = 0; j < tabuleiro.getColuna(); j++) {
                pecaXadrez p = (pecaXadrez) tabuleiro.peca(i, j);
                if (p instanceof Rei && p.getCor() == cor) {
                    return new Posicao(i, j);
                }
            }
        }
        throw new IllegalStateException("Não existe rei " + cor + " no tabuleiro.");
    }

    // confere se o próximo jogador está em xeque e se ainda tem alguma jogada
    private void atualizarSituacao() {
        boolean temJogada = false;

        for (int i = 0; i < tabuleiro.getLinha(); i++) {
            for (int j = 0; j < tabuleiro.getColuna(); j++) {
                pecaXadrez p = (pecaXadrez) tabuleiro.peca(i, j);
                if (p != null && p.getCor() == jogadorAtual && temMovimentoLegal(new Posicao(i, j))) {
                    temJogada = true;
                }
            }
        }

        xeque = estaEmXeque(jogadorAtual);
        xequeMate = xeque && !temJogada;
        empate = !xeque && !temJogada;
    }

    // peão que chega na última linha vira rainha
    private void promoverPeao(Posicao posicao) {
        pecaXadrez p = (pecaXadrez) tabuleiro.peca(posicao);
        int ultimaLinha = p.getCor() == Cor.BRANCO ? 0 : tabuleiro.getLinha() - 1;

        if (p instanceof Peao && posicao.getLinha() == ultimaLinha) {
            tabuleiro.removerPeca(posicao);
            tabuleiro.colocarPeca(new Rainha(tabuleiro, p.getCor()), posicao);
        }
    }

    private void validarPosicaoDeOrigem(Posicao posicao) {
        if (!tabuleiro.haUmaPeca(posicao)) {
            throw new xadrezExcecao("Não existe peça na posição de origem.");
        }
        if (jogadorAtual != ((pecaXadrez) tabuleiro.peca(posicao)).getCor()) {
            throw new xadrezExcecao("A peça escolhida não é sua.");
        }
        if (!temMovimentoLegal(posicao)) {
            throw new xadrezExcecao("Não há movimentos possíveis para a peça escolhida.");
        }
    }

    private void validarPosicaoDeDestino(Posicao origem, Posicao destino) {
        if (!movimentosLegais(origem)[destino.getLinha()][destino.getColuna()]) {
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
        colocarPecasPrincipais(1, Cor.BRANCO);
        colocarPeoes(2, Cor.BRANCO);
        colocarPecasPrincipais(8, Cor.PRETO);
        colocarPeoes(7, Cor.PRETO);
    }

    private void colocarPecasPrincipais(int linha, Cor cor) {
        colocarNovaPeca('a', linha, new Torre(tabuleiro, cor));
        colocarNovaPeca('b', linha, new Cavalo(tabuleiro, cor));
        colocarNovaPeca('c', linha, new Bispo(tabuleiro, cor));
        colocarNovaPeca('d', linha, new Rainha(tabuleiro, cor));
        colocarNovaPeca('e', linha, new Rei(tabuleiro, cor));
        colocarNovaPeca('f', linha, new Bispo(tabuleiro, cor));
        colocarNovaPeca('g', linha, new Cavalo(tabuleiro, cor));
        colocarNovaPeca('h', linha, new Torre(tabuleiro, cor));
    }

    private void colocarPeoes(int linha, Cor cor) {
        for (char coluna = 'a'; coluna <= 'h'; coluna++) {
            colocarNovaPeca(coluna, linha, new Peao(tabuleiro, cor));
        }
    }
}
