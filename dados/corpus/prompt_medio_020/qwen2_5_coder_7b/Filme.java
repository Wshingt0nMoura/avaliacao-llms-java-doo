class Filme extends Midia {
    private int duracao;

    public Filme(String titulo, int anoLancamento, int duracao) {
        super(titulo, anoLancamento);
        this.duracao = duracao;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    @Override
    public String toString() {
        return "Filme{" +
                "duracao=" + duracao +
                ", " + super.toString() +
                '}';
    }
}
