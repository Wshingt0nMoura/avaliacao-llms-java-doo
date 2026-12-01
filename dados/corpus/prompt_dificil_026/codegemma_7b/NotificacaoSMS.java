public class NotificacaoSMS implements Notificacao {
    private String destinatario;
    private String mensagem;

    public NotificacaoSMS(String destinatario, String mensagem) {
        this.destinatario = destinatario;
        this.mensagem = mensagem;
    }

    @Override
    public void enviar() {
        System.out.println("Enviando SMS para " + destinatario + ": " + mensagem);
    }
}
