import java.util.ArrayList;

class Banco {

    private ArrayList<ContaBancaria> contas;

    public Banco() {
        this.contas = new ArrayList<>();
    }

    public void cadastrarConta(ContaBancaria conta) {
        contas.add(conta);
    }

    public ContaBancaria pesquisarConta(int numeroConta) {
        for (ContaBancaria conta : contas) {
            if (conta.getNumeroConta() == numeroConta) {
                return conta;
            }
        }
        return null;
    }

    public void listarContas() {
        for (ContaBancaria conta : contas) {
            System.out.println(conta);
        }
    }
}
