public class Main {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("João", 1000);

        try {
            conta.depositar(500);
            conta.sacar(700);
        } catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
        } catch (ValorNegativoException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Saldo atual: " + conta.getSaldo());
    }
}
