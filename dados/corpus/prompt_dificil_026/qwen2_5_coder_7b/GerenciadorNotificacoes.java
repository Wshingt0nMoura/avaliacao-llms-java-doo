public class GerenciadorNotificacoes {
    private List<Notificacao> notificacoes;

    public GerenciadorNotificacoes() {
        this.notificacoes = new ArrayList<>();
    }

    public void adicionarNotificacao(Notificacao notificacao) {
        this.notificacoes.add(notificacao);
    }

    public void enviarNotificacoes(String mensagem) {
        for (Notificacao notificacao : notificacoes) {
            notificacao.enviar(mensagem);
        }
    }

}
