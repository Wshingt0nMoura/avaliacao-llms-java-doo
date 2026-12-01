import java.util.ArrayList;

class Banco {
    private ArrayList<ContaBancaria> contas;

    public Banco() {
        this.contas = new ArrayList<>();
    }

    public void cadastrarConta(ContaBancaria conta) {
        this.contas.add(conta);
    }

    public ContaBancaria pesquisarPorNumero(int numero) {
        for (ContaBancaria conta : this.contas) {
            if (conta.getNumero() == numero) {
                return conta;
            }
        }
        return null;
    }

    public void listarContas() {
        for (ContaBancaria conta : this.contas) {
            System.out.println(conta.getNumero() + " - " + conta.getSaldo());
        }
    }
}
