public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco();

        ContaBancaria conta1 = new ContaBancaria(1, 1000.0);
        ContaBancaria conta2 = new ContaBancaria(2, 2000.0);

        banco.cadastrarConta(conta1);
        banco.cadastrarConta(conta2);

        System.out.println("Conta 1: " + conta1.getSaldo());
        System.out.println("Conta 2: " + conta2.getSaldo());

        conta1.depositar(500.0);
        conta2.sacar(1500.0);

        System.out.println("Conta 1: " + conta1.getSaldo());
        System.out.println("Conta 2: " + conta2.getSaldo());

        ContaBancaria contaPesquisada = banco.pesquisarPorNumero(1);
        System.out.println("Conta pesquisada: " + contaPesquisada.getSaldo());

        banco.listarContas();
    }
}
