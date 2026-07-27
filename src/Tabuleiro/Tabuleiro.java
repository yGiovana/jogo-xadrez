package Tabuleiro;

public class Tabuleiro {

    private int linha;
    private int coluna;
    private Peca [][] pecas;

    public Tabuleiro(int l, int c) {
        this.linha = l;
        this.coluna = c;
        pecas = new Peca[linha][coluna];
    }

    public int getLinha() {
        return linha;
    }

    public void setLinha(int linha) {
        this.linha = linha;
    }

    public int getColuna() {
        return coluna;
    }

    public void setColuna(int coluna) {
        this.coluna = coluna;
    }

    public Peca peca(int linha, int coluna) {
        return pecas[linha][coluna];
    }

    public Peca peca(Posicao p) {
        return pecas[p.getLinha()][p.getColuna()];
    }

    public void colocarPeca(Peca peca, Posicao p) {
        pecas[p.getLinha()][p.getColuna()] = peca;
        peca.posicao = p;
    }

    public boolean posicaoExiste(int linha, int coluna) {
        return linha >= 0 && linha < getLinha() && coluna >= 0 && coluna < getColuna();
    }

    public boolean posicaoExiste(Posicao p) {
        return posicaoExiste(p.getLinha(), p.getColuna());
    }

    public boolean haUmaPeca(Posicao p) {
        return peca(p) != null;
    }

    public Peca removerPeca(Posicao p) {
        if (!posicaoExiste(p)) {
            throw new tabuleiroExcecao("Posição não existe no tabuleiro");
        }
        if (!haUmaPeca(p)) {
            return null;
        }
        Peca aux = peca(p);
        aux.posicao = null;
        pecas[p.getLinha()][p.getColuna()] = null;
        return aux;
    }

    @Override
    public String toString() {
        return "Tabuleiro{" +
                "linha=" + linha +
                ", coluna=" + coluna +
                '}';
    }
}