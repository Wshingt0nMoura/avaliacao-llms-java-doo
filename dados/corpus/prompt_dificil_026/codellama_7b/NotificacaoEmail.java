// Classe NotificacaoEmail
public class NotificacaoEmail implements Notificacao {
    private String destinatario;
    private String assunto;
    private String mensagem;

    public NotificacaoEmail(String destinatario, String assunto, String mensagem) {
        this.destinatario = destinatario;
        this.assunto = assunto;
        this.mensagem = mensagem;
    }

    @Override
    public void enviar() {
        // Implementação de envio de email
    }
}
