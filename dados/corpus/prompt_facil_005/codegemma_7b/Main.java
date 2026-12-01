public class Main {

    public static void main(String[] args) {
        Livro livro = new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 1943);

        try {
            livro.emprestar();
            System.out.println("Livro emprestado");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        livro.Devolver();
        System.out.println("Livro devolvido");

        System.out.println("Disponível: " + livro.isDisponivel());
    }
}
