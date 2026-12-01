// Classe NotificacaoPush
public class NotificacaoPush implements Notificacao {
    private String destinatario;
    private String titulo;
    private String mensagem;

    public NotificacaoPush(String destinatario, String titulo, String mensagem) {
        this.destinatario = destinatario;
        this.titulo = titulo;
        this.mensagem = mensagem;
    }

    @Override
    public void enviar() {
        // Implementação de envio de push notification
    }
}
