public class Livro {
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private boolean disponivel;

    public Livro(String titulo, String autor, int anoPublicacao) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.disponivel = true;
    }

    public void emprestar() {
        if (this.disponivel) {
            this.disponivel = false;
        } else {
            throw new IllegalStateException("Livro indisponível");
        }
    }

    public void devolver() {
        if (!this.disponivel) {
            this.disponivel = true;
        } else {
            throw new IllegalStateException("Livro já está disponível");
        }
    }

    public String getTitulo() {
        return this.titulo;
    }

    public String getAutor() {
        return this.autor;
    }

    public int getAnoPublicacao() {
        return this.anoPublicacao;
    }

    public boolean isDisponivel() {
        return this.disponivel;
    }
}
