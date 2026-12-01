public class Main {
    public static void main(String[] args) {
        Livro livro = new Livro("O Pequeno Principe", "Antoine de Saint-Exupéry", 1943);

        System.out.println("Livro disponível: " + livro.isDisponivel());

        livro.emprestar();

        System.out.println("Livro disponível: " + livro.isDisponivel());

        livro.devolver();

        System.out.println("Livro disponível: " + livro.isDisponivel());
    }
}
