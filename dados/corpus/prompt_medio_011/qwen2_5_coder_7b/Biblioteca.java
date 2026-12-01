import java.util.ArrayList;
import java.util.List;

class Biblioteca {
    private List<Livro> livros;

    public Biblioteca() {
        this.livros = new ArrayList<>();
    }

    public void cadastrarLivro(Livro livro) {
        livros.add(livro);
        System.out.println("Livro cadastrado com sucesso.");
    }

    public void listarLivros() {
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
        } else {
            for (Livro livro : livros) {
                System.out.println(livro);
            }
        }
    }

    public Livro pesquisarLivroPorTitulo(String titulo) {
        for (Livro livro : livros) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                return livro;
            }
        }
        return null;
    }

    public void emprestarLivro(String titulo) {
        Livro livro = pesquisarLivroPorTitulo(titulo);
        if (livro != null) {
            livro.emprestar();
        } else {
            System.out.println("Livro não encontrado.");
        }
    }

    public void devolverLivro(String titulo) {
        Livro livro = pesquisarLivroPorTitulo(titulo);
        if (livro != null) {
            livro.devolver();
        } else {
            System.out.println("Livro não encontrado.");
        }
    }
}
