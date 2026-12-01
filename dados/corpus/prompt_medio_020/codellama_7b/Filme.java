public class Filme extends Midia {
    private int duracao;

    public Filme(String titulo, int anoLancamento, int duracao) {
        super(titulo, anoLancamento);
        this.duracao = duracao;
    }

    public int getDuracao() {
        return this.duracao;
    }
}
