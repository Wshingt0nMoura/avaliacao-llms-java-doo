package br.com.exercicio;

class PagamentoBoleto implements MetodoPagamento {
    @Override
    public void processar() {
        System.out.println("Processando pagamento com boleto...");
    }
}
