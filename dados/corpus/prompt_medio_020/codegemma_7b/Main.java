public class Main {

    public static void main(String[] args) {
        Catalogo catalogo = new Catalogo();

        catalogo.cadastrarMidia(new Filme("O Senhor dos Anéis", 2001, 178));
        catalogo.cadastrarMidia(new Musica("Bohemian Rhapsody", 1975, "Queen", 354));

        List<Midia> midias = catalogo.listarMidias();

        for (Midia media : midias) {
            System.out.println(media.getTitulo());
        }
    }
}
