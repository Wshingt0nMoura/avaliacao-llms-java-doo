class Main {

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.cadastrarLivro("O Pequeno Príncipe", "Antoine de Saint-Exupéry");
        biblioteca.cadastrarLivro("Dom Casmurro", "Machado de Assis");
        biblioteca.listarLivros();
        System.out.println(biblioteca.pesquisarPorTitulo("O Pequeno Príncipe"));
        biblioteca.emprestarLivro("O Pequeno Príncipe");
        System.out.println(biblioteca.pesquisarPorTitulo("O Pequeno Príncipe"));
    }
}
