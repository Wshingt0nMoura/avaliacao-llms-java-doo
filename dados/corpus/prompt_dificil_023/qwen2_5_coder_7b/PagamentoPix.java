public class PagamentoPix implements MetodoPagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.println("Pagamento Pix no valor de R$" + valor + " realizado com sucesso.");
    }
}
