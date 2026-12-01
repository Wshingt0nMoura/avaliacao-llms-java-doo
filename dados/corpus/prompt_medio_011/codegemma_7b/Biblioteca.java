import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Livro> livros;

    public Biblioteca() {
        livros = new ArrayList<>();
    }

    public void cadastrarLivro(String titulo, String autor) {
        livros.add(new Livro(titulo, autor, true));
    }

    public void listarLivros() {
        for (Livro livro : livros) {
            System.out.println(livro);
        }
    }

    public Livro pesquisarPorTitulo(String titulo) {
        for (Livro livro : livros) {
            if (livro.getTitulo().equals(titulo)) {
                return livro;
            }
        }
        return null;
    }

    public void emprestarLivro(String titulo) {
        Livro livro = pesquisarPorTitulo(titulo);
        if (livro != null && livro.isDisponivel()) {
            livro.setDisponivel(false);
        } else {
            System.out.println("Livro não encontrado ou não disponível.");
        }
    }
}
