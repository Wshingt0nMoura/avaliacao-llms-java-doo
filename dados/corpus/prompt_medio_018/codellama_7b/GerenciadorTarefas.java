package br.com.gerenciador.tarefas;

public class GerenciadorTarefas {
    private List<Tarefa> tarefas;

    public GerenciadorTarefas() {
        this.tarefas = new ArrayList<>();
    }

    public void adicionarTarefa(Tarefa tarefa) {
        this.tarefas.add(tarefa);
    }

    public void removerTarefa(Tarefa tarefa) {
        this.tarefas.remove(tarefa);
    }

    public void concluirTarefa(Tarefa tarefa) {
        tarefa.setConcluida(true);
    }

    public List<Tarefa> listarTarefasPendentes() {
        return this.tarefas.stream()
                .filter(tarefa -> !tarefa.isConcluida())
                .collect(Collectors.toList());
    }

    public List<Tarefa> listarTarefasPorPrioridade(Prioridade prioridade) {
        return this.tarefas.stream()
                .filter(tarefa -> tarefa.getPrioridade() == prioridade)
                .collect(Collectors.toList());
    }
}
