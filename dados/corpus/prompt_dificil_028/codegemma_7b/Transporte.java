public class Transporte {
    public static void main(String[] args) {
        Caminhao caminhao = new Caminhao(100, 0.5);
        Navio navio = new Navio(200, 1.2);
        Aviao aviao = new Aviao(300, 2.5);

        caminhao.apresentarInformacoesDeslocamento();
        navio.apresentarInformacoesDeslocamento();
        aviao.apresentarInformacoesDeslocamento();
    }
}
