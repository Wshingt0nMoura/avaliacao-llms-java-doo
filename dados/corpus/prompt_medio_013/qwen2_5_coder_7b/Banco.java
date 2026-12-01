import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

class Banco {
    private List<ContaBancaria> contas;

    public Banco() {
        this.contas = new ArrayList<>();
    }

    public void cadastrarConta(ContaBancaria conta) {
        if (!contas.stream().anyMatch(c -> c.getNumero().equals(conta.getNumero()))) {
            contas.add(conta);
        } else {
            throw new IllegalArgumentException("Número de conta já cadastrado.");
        }
    }

    public Optional<ContaBancaria> pesquisarPorNumero(String numero) {
        return contas.stream().filter(c -> c.getNumero().equals(numero)).findFirst();
    }

    public void listarTodasContas() {
        for (ContaBancaria conta : contas) {
            System.out.println("Número da Conta: " + conta.getNumero() + ", Saldo: " + conta.getSaldo());
        }
    }
}
