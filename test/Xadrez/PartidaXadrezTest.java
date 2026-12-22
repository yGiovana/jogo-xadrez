package Xadrez;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PartidaXadrezTest {

    private partidaXadrez partida;

    @BeforeEach
    void iniciar() {
        partida = new partidaXadrez();
    }

    private static posicaoXadrez pos(String s) {
        return new posicaoXadrez(s.charAt(0), s.charAt(1) - '0');
    }

    // cada jogada tem origem e destino juntos, por exemplo "e2e4"
    private void jogar(String... jogadas) {
        for (String j : jogadas) {
            partida.performarMovimentoXadrez(pos(j.substring(0, 2)), pos(j.substring(2)));
        }
    }

    private boolean podeIr(String origem, String destino) {
        boolean[][] mat = partida.movimentosPossiveis(pos(origem));
        return mat[8 - (destino.charAt(1) - '0')][destino.charAt(0) - 'a'];
    }

    private String peca(String casa) {
        pecaXadrez p = partida.getPecas()[8 - (casa.charAt(1) - '0')][casa.charAt(0) - 'a'];
        return p == null ? "-" : p.toString();
    }

    @Test
    void bispoAndaSoNaDiagonal() {
        jogar("e2e4", "e7e5");
        assertTrue(podeIr("f1", "c4"));
        assertFalse(podeIr("f1", "f2"));
        assertFalse(podeIr("f1", "e1"));
    }

    @Test
    void rainhaAndaEmLinhaRetaENaDiagonal() {
        jogar("d2d4", "d7d5", "e2e4", "e7e5");
        assertTrue(podeIr("d1", "d3"));
        assertTrue(podeIr("d1", "g4"));
    }

    @Test
    void naoPodeMoverPecaDoAdversario() {
        assertThrows(xadrezExcecao.class, () -> jogar("e7e5"));
    }

    @Test
    void xequeMateDoLouco() {
        jogar("f2f3", "e7e5", "g2g4", "d8h4");
        assertTrue(partida.isXeque());
        assertTrue(partida.isXequeMate());
        assertFalse(partida.isEmpate());
    }

    @Test
    void naoPodeDeixarOProprioReiEmXeque() {
        jogar("e2e4", "e7e5", "d2d3", "f8b4");
        assertTrue(partida.isXeque());
        assertThrows(xadrezExcecao.class, () -> jogar("a2a3"));
        jogar("c2c3");
        assertFalse(partida.isXeque());
    }

    @Test
    void empatePorAfogamento() {
        jogar("e2e3", "a7a5", "d1h5", "a8a6", "h5a5", "h7h5", "h2h4", "a6h6", "a5c7", "f7f6",
                "c7d7", "e8f7", "d7b7", "d8d3", "b7b8", "d3h7", "b8c8", "f7g6", "c8e6");
        assertTrue(partida.isEmpate());
        assertFalse(partida.isXequeMate());
    }

    @Test
    void roquePequenoMoveReiETorre() {
        jogar("e2e4", "e7e5", "g1f3", "g8f6", "f1c4", "f8c5", "e1g1");
        assertEquals("R", peca("g1"));
        assertEquals("T", peca("f1"));
        assertEquals("-", peca("e1"));
        assertEquals("-", peca("h1"));
    }

    @Test
    void roqueGrandeMoveReiETorre() {
        jogar("d2d4", "d7d5", "b1c3", "b8c6", "c1f4", "c8f5", "d1d2", "d8d7", "e1c1");
        assertEquals("R", peca("c1"));
        assertEquals("T", peca("d1"));
        assertEquals("-", peca("a1"));
    }

    @Test
    void roqueNaoValeDepoisQueOReiSeMoveu() {
        jogar("e2e4", "e7e5", "g1f3", "g8f6", "f1c4", "f8c5", "e1e2", "a7a6", "e2e1", "a6a5");
        assertFalse(podeIr("e1", "g1"));
    }

    @Test
    void roqueNaoPassaPorCasaAtacada() {
        // o bispo preto em a6 ataca f1
        jogar("e2e4", "b7b6", "g1f3", "c8a6", "g2g3", "g8f6", "f1h3", "h7h6");
        assertThrows(xadrezExcecao.class, () -> jogar("e1g1"));
        // com f1 livre do ataque, o mesmo roque passa a valer
        jogar("d2d3", "h6h5", "e1g1");
        assertEquals("R", peca("g1"));
    }

    @Test
    void enPassantCapturaOPeaoVizinho() {
        jogar("e2e4", "a7a6", "e4e5", "d7d5", "e5d6");
        assertEquals("P", peca("d6"));
        assertEquals("-", peca("d5"));
        assertEquals("-", peca("e5"));
    }

    @Test
    void enPassantSoValeNaJogadaSeguinte() {
        jogar("e2e4", "a7a6", "e4e5", "d7d5");
        assertTrue(podeIr("e5", "d6"));
        jogar("h2h3", "h7h6");
        assertFalse(podeIr("e5", "d6"));
    }

    @Test
    void promocaoDeixaEscolherAPeca() {
        jogar("a2a4", "b7b5", "a4b5", "a7a6", "b5a6", "c8b7", "a6b7", "h7h6");
        assertTrue(partida.ehPromocao(pos("b7"), pos("a8")));
        partida.performarMovimentoXadrez(pos("b7"), pos("a8"), 'C');
        assertEquals("C", peca("a8"));
    }

    @Test
    void promocaoInvalidaNaoAlteraAPartida() {
        jogar("a2a4", "b7b5", "a4b5", "a7a6", "b5a6", "c8b7", "a6b7", "h7h6");
        assertThrows(xadrezExcecao.class,
                () -> partida.performarMovimentoXadrez(pos("b7"), pos("a8"), 'R'));
        assertEquals("P", peca("b7"));
        assertEquals(Cor.BRANCO, partida.getJogadorAtual());
    }
}
