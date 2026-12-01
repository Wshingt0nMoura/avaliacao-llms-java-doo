public class SistemaBancario {

    public static void main(String[] args) {
        Banco banco = new Banco();

        banco.cadastrarConta(new ContaBancaria("João", 123456789));
        banco.cadastrarConta(new ContaBancaria("Maria", 987654321));

        banco.pesquisarConta(123456789);
        banco.listarContas();
    }
}
