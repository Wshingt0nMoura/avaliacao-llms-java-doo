public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        Livro livro1 = new Livro("O Pequeno Principe", "Antoine de Saint-Exupéry");
        Livro livro2 = new Livro("1984", "George Orwell");
        Livro livro3 = new Livro("O Alquimista", "Paulo Coelho");

        biblioteca.cadastrarLivro(livro1);
        biblioteca.cadastrarLivro(livro2);
        biblioteca.cadastrarLivro(livro3);

        biblioteca.listarLivros();

        biblioteca.pesquisarPorTitulo("1984");

        biblioteca.emprestarLivro("O Pequeno Principe");
        biblioteca.devolverLivro("O Pequeno Principe");

        biblioteca.listarLivros();
    }
}
