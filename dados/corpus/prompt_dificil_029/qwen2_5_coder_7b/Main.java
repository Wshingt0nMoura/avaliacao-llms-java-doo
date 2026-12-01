public class Main {
    public static void main(String[] args) {
        try {
            ContaBancaria conta = new ContaBancaria("João", 1000.0);
            conta.depositar(500.0);
            System.out.println("Saldo após depósito: " + conta.getSaldo());

            conta.sacar(200.0);
            System.out.println("Saldo após saque: " + conta.getSaldo());

            conta.sacar(1500.0);
        } catch (SaldoInsuficienteException e) {
            System.err.println("Erro: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }
}
