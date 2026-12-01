public class GerenciadorTarefas {

    private List<Tarefa> tarefas;

    public GerenciadorTarefas() {
        this.tarefas = new ArrayList<>();
    }

    public void adicionarTarefa(String descricao, int prioridade) {
        tarefas.add(new Tarefa(descricao, prioridade));
    }

    public void removerTarefa(String descricao) {
        tarefas.removeIf(tarefa -> tarefa.getDescricao().equals(descricao));
    }

    public void concluirTarefa(String descricao) {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getDescricao().equals(descricao)) {
                tarefa.completar();
                break;
            }
        }
    }

    public List<Tarefa> listarTarefasPendentes() {
        return tarefas.stream().filter(tarefa -> !tarefa.isCompletada()).collect(Collectors.toList());
    }

    public List<Tarefa> filtrarPorPrioridade(int prioridade) {
        return tarefas.stream().filter(tarefa -> tarefa.getPrioridade() == prioridade).collect(Collectors.toList());
    }
}
