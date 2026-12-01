package br.com.gerenciador.tarefas;

public class Main {
    public static void main(String[] args) {
        GerenciadorTarefas gerenciador = new GerenciadorTarefas();

        Tarefa tarefa1 = new Tarefa("Tarefa 1", Prioridade.ALTA);
        Tarefa tarefa2 = new Tarefa("Tarefa 2", Prioridade.MEDIA);
        Tarefa tarefa3 = new Tarefa("Tarefa 3", Prioridade.BAIXA);

        gerenciador.adicionarTarefa(tarefa1);
        gerenciador.adicionarTarefa(tarefa2);
        gerenciador.adicionarTarefa(tarefa3);

        System.out.println("Tarefas pendentes:");
        gerenciador.listarTarefasPendentes().forEach(System.out::println);

        System.out.println("Tarefas por prioridade:");
        gerenciador.listarTarefasPorPrioridade(Prioridade.ALTA).forEach(System.out::println);
        gerenciador.listarTarefasPorPrioridade(Prioridade.MEDIA).forEach(System.out::println);
        gerenciador.listarTarefasPorPrioridade(Prioridade.BAIXA).forEach(System.out::println);
    }
}
