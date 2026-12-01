package br.com.exercicio;

class PagamentoCartao implements MetodoPagamento {
    @Override
    public void processar() {
        System.out.println("Processando pagamento com cartão...");
    }
}
