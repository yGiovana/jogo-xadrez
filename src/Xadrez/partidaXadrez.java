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
    // casa que um peão acabou de pular ao andar duas casas (null se não houver)
    private Posicao casaEnPassant;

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

    // diz se a jogada leva um peão até a última linha
    public boolean ehPromocao(posicaoXadrez posicaoOrigem, posicaoXadrez posicaoDestino) {
        Posicao origem = posicaoOrigem.toPosicao();
        Posicao destino = posicaoDestino.toPosicao();

        validarPosicaoDeOrigem(origem);
        validarPosicaoDeDestino(origem, destino);

        return ehPromocao(origem, destino);
    }

    private boolean ehPromocao(Posicao origem, Posicao destino) {
        return tabuleiro.peca(origem) instanceof Peao
                && (destino.getLinha() == 0 || destino.getLinha() == tabuleiro.getLinha() - 1);
    }

    // se a jogada for uma promoção, o peão vira rainha
    public pecaXadrez performarMovimentoXadrez(posicaoXadrez posicaoOrigem, posicaoXadrez posicaoDestino) {
        return performarMovimentoXadrez(posicaoOrigem, posicaoDestino, 'D');
    }

    // executa a jogada (origem -> destino), troca o turno e devolve a peça capturada (ou null)
    // promocao: D (rainha), T (torre), B (bispo) ou C (cavalo), usada só quando o peão é promovido
    public pecaXadrez performarMovimentoXadrez(posicaoXadrez posicaoOrigem, posicaoXadrez posicaoDestino, char promocao) {
        Posicao origem = posicaoOrigem.toPosicao();
        Posicao destino = posicaoDestino.toPosicao();

        validarPosicaoDeOrigem(origem);
        validarPosicaoDeDestino(origem, destino);

        pecaXadrez pecaPromovida = ehPromocao(origem, destino) ? criarPecaPromovida(promocao) : null;

        Peca pecaCapturada = fazerMovimento(origem, destino);

        if (pecaPromovida != null) {
            tabuleiro.removerPeca(destino);
            tabuleiro.colocarPeca(pecaPromovida, destino);
        }

        atualizarEnPassant(origem, destino);
        trocarTurno();
        atualizarSituacao();

        return (pecaXadrez) pecaCapturada;
    }

    private pecaXadrez criarPecaPromovida(char letra) {
        switch (Character.toUpperCase(letra)) {
            case 'D': return new Rainha(tabuleiro, jogadorAtual);
            case 'T': return new Torre(tabuleiro, jogadorAtual);
            case 'B': return new Bispo(tabuleiro, jogadorAtual);
            case 'C': return new Cavalo(tabuleiro, jogadorAtual);
            default: throw new xadrezExcecao("Peça de promoção inválida. Use D, T, B ou C.");
        }
    }

    private void atualizarEnPassant(Posicao origem, Posicao destino) {
        boolean andouDuasCasas = Math.abs(destino.getLinha() - origem.getLinha()) == 2;

        if (tabuleiro.peca(destino) instanceof Peao && andouDuasCasas) {
            casaEnPassant = new Posicao((origem.getLinha() + destino.getLinha()) / 2, origem.getColuna());
        } else {
            casaEnPassant = null;
        }
    }

    private boolean ehCasaEnPassant(Posicao posicao) {
        return casaEnPassant != null
                && casaEnPassant.getLinha() == posicao.getLinha()
                && casaEnPassant.getColuna() == posicao.getColuna();
    }

    private Peca fazerMovimento(Posicao origem, Posicao destino) {
        pecaXadrez p = (pecaXadrez) tabuleiro.removerPeca(origem);
        Peca pecaCapturada = tabuleiro.removerPeca(destino);

        // en passant: o peão capturado está ao lado da origem, e não no destino
        if (p instanceof Peao && pecaCapturada == null && origem.getColuna() != destino.getColuna()) {
            pecaCapturada = tabuleiro.removerPeca(new Posicao(origem.getLinha(), destino.getColuna()));
        }

        tabuleiro.colocarPeca(p, destino);
        p.aumentarMovimentos();

        if (ehRoque(p, origem, destino)) {
            Posicao torre = origemDaTorre(origem, destino);
            fazerMovimento(torre, destinoDaTorre(origem, destino));
        }

        return pecaCapturada;
    }

    private void desfazerMovimento(Posicao origem, Posicao destino, Peca pecaCapturada) {
        pecaXadrez p = (pecaXadrez) tabuleiro.removerPeca(destino);
        tabuleiro.colocarPeca(p, origem);
        p.diminuirMovimentos();

        if (ehRoque(p, origem, destino)) {
            Posicao torre = origemDaTorre(origem, destino);
            desfazerMovimento(torre, destinoDaTorre(origem, destino), null);
        }

        if (pecaCapturada != null) {
            boolean foiEnPassant = p instanceof Peao && ehCasaEnPassant(destino);
            tabuleiro.colocarPeca(pecaCapturada,
                    foiEnPassant ? new Posicao(origem.getLinha(), destino.getColuna()) : destino);
        }
    }

    // no roque o rei anda duas casas para o lado
    private boolean ehRoque(pecaXadrez p, Posicao origem, Posicao destino) {
        return p instanceof Rei && Math.abs(destino.getColuna() - origem.getColuna()) == 2;
    }

    private Posicao origemDaTorre(Posicao origemRei, Posicao destinoRei) {
        boolean paraDireita = destinoRei.getColuna() > origemRei.getColuna();
        return new Posicao(origemRei.getLinha(), paraDireita ? tabuleiro.getColuna() - 1 : 0);
    }

    // a torre fica na casa que o rei pulou
    private Posicao destinoDaTorre(Posicao origemRei, Posicao destinoRei) {
        return new Posicao(origemRei.getLinha(), (origemRei.getColuna() + destinoRei.getColuna()) / 2);
    }

    // movimentos da peça mais as jogadas especiais, sem os que deixariam o próprio rei em xeque
    private boolean[][] movimentosLegais(Posicao origem) {
        pecaXadrez peca = (pecaXadrez) tabuleiro.peca(origem);
        boolean[][] mat = peca.movimentosPossiveis();

        if (peca instanceof Rei) {
            adicionarRoque(mat, origem, peca, 1);
            adicionarRoque(mat, origem, peca, -1);
        } else if (peca instanceof Peao) {
            adicionarEnPassant(mat, origem, peca);
        }

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                if (mat[i][j] && deixaReiEmXeque(origem, new Posicao(i, j), peca.getCor())) {
                    mat[i][j] = false;
                }
            }
        }

        return mat;
    }

    // simula a jogada, confere o rei e desfaz
    private boolean deixaReiEmXeque(Posicao origem, Posicao destino, Cor cor) {
        Peca pecaCapturada = fazerMovimento(origem, destino);
        boolean emXeque = estaEmXeque(cor);
        desfazerMovimento(origem, destino, pecaCapturada);
        return emXeque;
    }

    // direcao: 1 para o roque pequeno (lado do rei) e -1 para o grande (lado da rainha)
    private void adicionarRoque(boolean[][] mat, Posicao origem, pecaXadrez rei, int direcao) {
        if (rei.jaMoveu() || estaEmXeque(rei.getCor())) {
            return;
        }

        int linha = origem.getLinha();
        int colunaTorre = direcao == 1 ? tabuleiro.getColuna() - 1 : 0;
        pecaXadrez torre = (pecaXadrez) tabuleiro.peca(linha, colunaTorre);

        if (!(torre instanceof Torre) || torre.getCor() != rei.getCor() || torre.jaMoveu()) {
            return;
        }

        for (int coluna = origem.getColuna() + direcao; coluna != colunaTorre; coluna += direcao) {
            if (tabuleiro.peca(linha, coluna) != null) {
                return;
            }
        }

        // o rei não pode passar por uma casa atacada
        if (!deixaReiEmXeque(origem, new Posicao(linha, origem.getColuna() + direcao), rei.getCor())) {
            mat[linha][origem.getColuna() + 2 * direcao] = true;
        }
    }

    private void adicionarEnPassant(boolean[][] mat, Posicao origem, pecaXadrez peao) {
        int direcao = peao.getCor() == Cor.BRANCO ? -1 : 1;

        if (casaEnPassant != null
                && casaEnPassant.getLinha() == origem.getLinha() + direcao
                && Math.abs(casaEnPassant.getColuna() - origem.getColuna()) == 1) {
            mat[casaEnPassant.getLinha()][casaEnPassant.getColuna()] = true;
        }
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
