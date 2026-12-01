public class Main {
    public static void main(String[] args) {
        Compra compraPix = new Compra(new PagamentoPix());
        compraPix.realizarCompra(150.0);

        Compra compraCartao = new Compra(new PagamentoCartao());
        compraCartao.realizarCompra(200.0);

        Compra compraBoleto = new Compra(new PagamentoBoleto());
        compraBoleto.realizarCompra(100.0);
    }
}
