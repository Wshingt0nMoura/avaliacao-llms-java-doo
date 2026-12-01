public class Compra {
    private MetodoPagamento metodoPagamento;

    public Compra(MetodoPagamento metodoPagamento) {
        this.metodoPagamento = metodoPagamento;
    }

    public void realizarCompra(double valor) {
        metodoPagamento.processarPagamento(valor);
    }

}
