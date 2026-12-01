public class Main {
    public static void main(String[] args) {
        GerenciadorNotificacoes gerenciador = new GerenciadorNotificacoes();
        gerenciador.adicionarNotificacao(new NotificacaoEmail());
        gerenciador.adicionarNotificacao(new NotificacaoSMS());
        gerenciador.adicionarNotificacao(new NotificacaoPush());

        gerenciador.enviarNotificacoes("Mensagem de teste");
    }
}
