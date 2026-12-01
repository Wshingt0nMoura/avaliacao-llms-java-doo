import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco();

        ContaBancaria conta1 = new ContaBancaria("12345");
        ContaBancaria conta2 = new ContaBancaria("67890");

        banco.cadastrarConta(conta1);
        banco.cadastrarConta(conta2);

        conta1.depositar(1000.0);
        conta2.depositar(500.0);

        Optional<ContaBancaria> contaEncontrada = banco.pesquisarPorNumero("12345");
        contaEncontrada.ifPresent(conta -> {
            System.out.println("Saldo da conta 12345: " + conta.getSaldo());
            conta.sacar(200.0);
            System.out.println("Novo saldo da conta 12345: " + conta.getSaldo());
        });

        banco.listarTodasContas();
    }
}
