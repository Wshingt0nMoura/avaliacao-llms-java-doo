public class Main {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("João Silva", 1000.0);

        System.out.println("Saldo inicial: " + conta.getSaldo());

        try {
            conta.depositar(500.0);
            System.out.println("Depósito realizado. Novo saldo: " + conta.getSaldo());

            conta.sacar(200.0);
            System.out.println("Saque realizado. Novo saldo: " + conta.getSaldo());

            conta.sacar(1500.0);
        } catch (IllegalArgumentException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }
}
