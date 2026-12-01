public class GerenciadorNotificacoes {
    private List<Notificacao> notificacoes;

    public GerenciadorNotificacoes(List<Notificacao> notificacoes) {
        this.notificacoes = notificacoes;
    }

    public void enviarTodas() {
        for (Notificacao notificacao : notificacoes) {
            notificacao.enviar();
        }
    }
}
