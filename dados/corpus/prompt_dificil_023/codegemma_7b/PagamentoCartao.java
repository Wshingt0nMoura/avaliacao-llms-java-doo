class PagamentoCartao implements MetodoPagamento {
    private String numeroCartao;
    private String cvv;

    public PagamentoCartao(String numeroCartao, String cvv) {
        this.numeroCartao = numeroCartao;
        this.cvv = cvv;
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento realizado via cartão de crédito.");
    }
}
