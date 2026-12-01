import java.util.Scanner;

public class Estoque {
    private String nomeProduto;
    private int quantidadeDisponivel;

    public Estoque(String nomeProduto, int quantidadeDisponivel) {
        this.nomeProduto = nomeProduto;
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    public void adicionarUnidades(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior ou igual a zero.");
        }
        this.quantidadeDisponivel += quantidade;
    }

    public void retirarUnidades(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior ou igual a zero.");
        }
        if (this.quantidadeDisponivel - quantidade < 0) {
            throw new IllegalStateException("Não há quantidade suficiente disponível.");
        }
        this.quantidadeDisponivel -= quantidade;
    }

    public int consultarQuantidade() {
        return this.quantidadeDisponivel;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nome do produto: ");
        String nomeProduto = scanner.nextLine();

        System.out.print("Quantidade disponível: ");
        int quantidadeDisponivel = scanner.nextInt();

        Estoque estoque = new Estoque(nomeProduto, quantidadeDisponivel);

        System.out.println("Adicionando 5 unidades...");
        estoque.adicionarUnidades(5);

        System.out.println("Retirando 3 unidades...");
        estoque.retirarUnidades(3);

        System.out.println("Consultando quantidade disponível...");
        System.out.println(estoque.consultarQuantidade());

        scanner.close();
    }
}
