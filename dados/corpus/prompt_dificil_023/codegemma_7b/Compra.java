class Compra {
    private MetodoPagamento metodoPagamento;

    public Compra(MetodoPagamento metodoPagamento) {
        this.metodoPagamento = metodoPagamento;
    }

    public void realizarPagamento() {
        metodoPagamento.processarPagamento();
    }
}
