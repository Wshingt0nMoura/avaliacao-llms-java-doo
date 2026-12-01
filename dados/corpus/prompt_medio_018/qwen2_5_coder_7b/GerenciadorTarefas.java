import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class GerenciadorTarefas {
    private List<Tarefa> tarefas;

    public GerenciadorTarefas() {
        this.tarefas = new ArrayList<>();
    }

    public void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
    }

    public void removerTarefa(Tarefa tarefa) {
        tarefas.remove(tarefa);
    }

    public void concluirTarefa(Tarefa tarefa) {
        tarefa.concluir();
    }

    public List<Tarefa> listarTarefasPendentes() {
        return tarefas.stream()
                .filter(tarefa -> !tarefa.isConcluida())
                .collect(Collectors.toList());
    }

    public List<Tarefa> filtrarTarefasPorPrioridade(int prioridade) {
        return tarefas.stream()
                .filter(tarefa -> tarefa.getPrioridade() == prioridade)
                .collect(Collectors.toList());
    }

    @Override
    public String toString() {
        return "GerenciadorTarefas{" +
                "tarefas=" + tarefas +
                '}';
    }
}
