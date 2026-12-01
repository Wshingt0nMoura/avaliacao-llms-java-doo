import java.util.List;

public class Main {
    public static void main(String[] args) {
        Catalogo catalogo = new Catalogo();

        Filme filme1 = new Filme("Oito Mulheres", 2022, 120);
        Musica musica1 = new Musica("Senhor do Tempo", 2022, "Luisa Mizuki", 240);

        catalogo.cadastrarMidia(filme1);
        catalogo.cadastrarMidia(musica1);

        List<Midia> midias = catalogo.listarMidias();

        for (Midia midia : midias) {
            System.out.println(midia.getTitulo() + " - " + midia.getAnoLancamento());
        }
    }
}
