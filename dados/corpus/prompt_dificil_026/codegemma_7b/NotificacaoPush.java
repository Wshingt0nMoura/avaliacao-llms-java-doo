public class NotificacaoPush implements Notificacao {
    private String dispositivo;
    private String mensagem;

    public NotificacaoPush(String dispositivo, String mensagem) {
        this.dispositivo = dispositivo;
        this.mensagem = mensagem;
    }

    @Override
    public void enviar() {
        System.out.println("Enviando push para " + dispositivo + ": " + mensagem);
    }
}
