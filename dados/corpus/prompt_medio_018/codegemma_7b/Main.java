public class Main {

    public static void main(String[] args) {
        GerenciadorTarefas gerenciador = new GerenciadorTarefas();

        gerenciador.adicionarTarefa("Estudar Java", 3);
        gerenciador.adicionarTarefa("Fazer exercícios", 2);
        gerenciador.adicionarTarefa("Ler livros", 1);

        gerenciador.listarTarefasPendentes().forEach(System.out::println);

        gerenciador.concluirTarefa("Estudar Java");

        gerenciador.listarTarefasPendentes().forEach(System.out::println);
    }
}
