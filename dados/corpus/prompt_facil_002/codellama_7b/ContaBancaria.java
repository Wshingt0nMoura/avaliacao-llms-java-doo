import java.util.Scanner;

public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("Valor inválido para depósito");
        }
        this.saldo += valor;
    }

    public void sacar(double valor) {
        if (valor < 0 || valor > this.saldo) {
            throw new IllegalArgumentException("Valor inválido para saque");
        }
        this.saldo -= valor;
    }

    public double consultarSaldo() {
        return this.saldo;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o nome do titular da conta: ");
        String titular = scanner.nextLine();

        System.out.print("Informe o saldo inicial da conta: ");
        double saldoInicial = scanner.nextDouble();

        ContaBancaria conta = new ContaBancaria(titular, saldoInicial);

        System.out.println("Conta criada com sucesso!");
        System.out.println("Titular: " + conta.titular);
        System.out.println("Saldo: " + conta.consultarSaldo());

        System.out.print("Informe o valor a ser depositado: ");
        double valorDeposito = scanner.nextDouble();
        conta.depositar(valorDeposito);
        System.out.println("Depósito realizado com sucesso!");
        System.out.println("Saldo atual: " + conta.consultarSaldo());

        System.out.print("Informe o valor a ser sacado: ");
        double valorSaque = scanner.nextDouble();
        conta.sacar(valorSaque);
        System.out.println("Saque realizado com sucesso!");
        System.out.println("Saldo atual: " + conta.consultarSaldo());

        scanner.close();
    }
}
