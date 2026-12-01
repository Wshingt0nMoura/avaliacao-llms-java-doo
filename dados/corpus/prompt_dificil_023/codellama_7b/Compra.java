package br.com.exercicio;

import java.util.Scanner;

public class Compra {
    private MetodoPagamento metodoPagamento;

    public Compra(MetodoPagamento metodoPagamento) {
        this.metodoPagamento = metodoPagamento;
    }

    public void processarPagamento() {
        metodoPagamento.processar();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o método de pagamento (1 - Pix, 2 - Cartão, 3 - Boleto): ");
        int opcao = scanner.nextInt();

        switch (opcao) {
            case 1:
                MetodoPagamento pix = new PagamentoPix();
                Compra compra = new Compra(pix);
                compra.processarPagamento();
                break;
            case 2:
                MetodoPagamento cartao = new PagamentoCartao();
                compra = new Compra(cartao);
                compra.processarPagamento();
                break;
            case 3:
                MetodoPagamento boleto = new PagamentoBoleto();
                compra = new Compra(boleto);
                compra.processarPagamento();
                break;
            default:
                System.out.println("Opção inválida!");
                break;
        }
    }
}
