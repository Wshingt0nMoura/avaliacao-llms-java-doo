package br.com.exercicio;

class PagamentoPix implements MetodoPagamento {
    @Override
    public void processar() {
        System.out.println("Processando pagamento com Pix...");
    }
}
