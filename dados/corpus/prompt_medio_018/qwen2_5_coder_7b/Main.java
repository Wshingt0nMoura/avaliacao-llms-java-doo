public class Main {
    public static void main(String[] args) {
        GerenciadorTarefas gerenciador = new GerenciadorTarefas();

        Tarefa tarefa1 = new Tarefa("Fazer compras", 1);
        Tarefa tarefa2 = new Tarefa("Estudar Java", 2);
        Tarefa tarefa3 = new Tarefa("Limpar a casa", 1);

        gerenciador.adicionarTarefa(tarefa1);
        gerenciador.adicionarTarefa(tarefa2);
        gerenciador.adicionarTarefa(tarefa3);

        System.out.println("Tarefas pendentes:");
        gerenciador.listarTarefasPendentes().forEach(System.out::println);

        System.out.println("\nTarefas com prioridade 1:");
        gerenciador.filtrarTarefasPorPrioridade(1).forEach(System.out::println);

        gerenciador.concluirTarefa(tarefa1);

        System.out.println("\nTarefas pendentes após concluir a tarefa 1:");
        gerenciador.listarTarefasPendentes().forEach(System.out::println);
    }
}
