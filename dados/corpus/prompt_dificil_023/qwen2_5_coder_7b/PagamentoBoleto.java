public class PagamentoBoleto implements MetodoPagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.println("Pagamento Boleto no valor de R$" + valor + " realizado com sucesso.");
    }
}
