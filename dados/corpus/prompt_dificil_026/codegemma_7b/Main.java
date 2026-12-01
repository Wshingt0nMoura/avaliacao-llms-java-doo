public class Main {
    public static void main(String[] args) {
        List<Notificacao> notificacoes = Arrays.asList(
                new NotificacaoEmail("john@example.com", "Mensagem de email"),
                new NotificacaoSMS("555-123-4567", "Mensagem de SMS"),
                new NotificacaoPush("dispositivo1", "Mensagem de push")
        );

        GerenciadorNotificacoes gerenciador = new GerenciadorNotificacoes(notificacoes);
        gerenciador.enviarTodas();
    }
}
