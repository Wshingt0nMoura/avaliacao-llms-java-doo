public class NotificacaoEmail implements Notificacao {
    private String destinatario;
    private String mensagem;

    public NotificacaoEmail(String destinatario, String mensagem) {
        this.destinatario = destinatario;
        this.mensagem = mensagem;
    }

    @Override
    public void enviar() {
        System.out.println("Enviando email para " + destinatario + ": " + mensagem);
    }
}
