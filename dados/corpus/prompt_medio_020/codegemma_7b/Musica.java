public class Musica extends Midia {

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

    public int getDuracao() {
        return duracao;
    }
}
