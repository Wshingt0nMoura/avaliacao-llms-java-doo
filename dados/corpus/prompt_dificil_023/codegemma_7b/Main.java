public class Main {
    public static void main(String[] args) {
        MetodoPagamento pix = new PagamentoPix("chave_pix");
        MetodoPagamento cartao = new PagamentoCartao("numero_cartao", "cvv");
        MetodoPagamento boleto = new PagamentoBoleto("codigo_barras");

        Compra compraPix = new Compra(pix);
        Compra compraCartao = new Compra(cartao);
        Compra compraBoleto = new Compra(boleto);

        compraPix.realizarPagamento();
        compraCartao.realizarPagamento();
        compraBoleto.realizarPagamento();
    }
}
