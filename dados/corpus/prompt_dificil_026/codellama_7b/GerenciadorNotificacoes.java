// Classe GerenciadorNotificacoes
public class GerenciadorNotificacoes {
    private List<Notificacao> notificacoes;

    public GerenciadorNotificacoes() {
        this.notificacoes = new ArrayList<>();
    }

    public void adicionarNotificacao(Notificacao notificacao) {
        this.notificacoes.add(notificacao);
    }

    public void enviarTodasNotificacoes() {
        for (Notificacao notificacao : this.notificacoes) {
            notificacao.enviar();
        }
    }
}
