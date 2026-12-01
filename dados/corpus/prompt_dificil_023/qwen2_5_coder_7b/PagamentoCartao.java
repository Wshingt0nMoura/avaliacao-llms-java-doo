public class PagamentoCartao implements MetodoPagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.println("Pagamento Cartão no valor de R$" + valor + " realizado com sucesso.");
    }
}
