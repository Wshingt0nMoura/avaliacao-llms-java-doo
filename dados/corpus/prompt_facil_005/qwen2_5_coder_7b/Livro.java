public class Livro {
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private boolean disponibilidade;

    public Livro(String titulo, String autor, int anoPublicacao) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.disponibilidade = true;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public boolean isDisponibilidade() {
        return disponibilidade;
    }

    public void emprestar() throws Exception {
        if (!disponibilidade) {
            throw new Exception("O livro não está disponível para empréstimo.");
        }
        disponibilidade = false;
        System.out.println("Livro emprestado: " + titulo);
    }

    public void devolver() {
        disponibilidade = true;
        System.out.println("Livro devolvido: " + titulo);
    }

}
