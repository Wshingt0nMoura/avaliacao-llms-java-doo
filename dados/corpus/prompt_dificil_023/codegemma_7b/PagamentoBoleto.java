class PagamentoBoleto implements MetodoPagamento {
    private String codigoBarras;

    public PagamentoBoleto(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento realizado via boleto bancário.");
    }
}
