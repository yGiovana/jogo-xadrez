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

        @Override
        public String toString() {
            return "Tabuleiro{" +
                    "linha=" + linha +
                    ", coluna=" + coluna +
                    '}';
        }
    }


