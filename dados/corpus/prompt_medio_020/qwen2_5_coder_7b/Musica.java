class Musica extends Midia {
    private String artista;
    private int duracao;

    public Musica(String titulo, int anoLancamento, String artista, int duracao) {
        super(titulo, anoLancamento);
        this.artista = artista;
        this.duracao = duracao;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    @Override
    public String toString() {
        return "Musica{" +
                "artista='" + artista + '\'' +
                ", duracao=" + duracao +
                ", " + super.toString() +
                '}';
    }
}
