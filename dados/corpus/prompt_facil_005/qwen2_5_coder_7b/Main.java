public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("1984", "George Orwell", 1949);

        try {
            livro1.emprestar();
            livro1.emprestar(); // Tentativa de emprestar novamente
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        livro1.devolver();
        try {
            livro1.emprestar();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
