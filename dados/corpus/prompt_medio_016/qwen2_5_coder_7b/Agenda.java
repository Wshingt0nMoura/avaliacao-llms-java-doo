import java.util.ArrayList;
import java.util.List;

public class Agenda {
    private List<Contato> contatos;

    public Agenda() {
        this.contatos = new ArrayList<>();
    }

    public void adicionarContato(Contato contato) throws Exception {
        if (contato == null) {
            throw new IllegalArgumentException("Contato não pode ser nulo");
        }
        if (contatos.stream().anyMatch(c -> c.getTelefone().equals(contato.getTelefone()))) {
            throw new Exception("Contato com telefone já existente");
        }
        contatos.add(contato);
    }

    public void removerContato(String telefone) throws Exception {
        if (telefone == null || telefone.isEmpty()) {
            throw new IllegalArgumentException("Telefone não pode ser vazio");
        }
        contatos.removeIf(c -> c.getTelefone().equals(telefone));
    }

    public Contato pesquisarContato(String telefone) {
        if (telefone == null || telefone.isEmpty()) {
            throw new IllegalArgumentException("Telefone não pode ser vazio");
        }
        return contatos.stream()
                .filter(c -> c.getTelefone().equals(telefone))
                .findFirst()
                .orElse(null);
    }

    public List<Contato> listarContatos() {
        return new ArrayList<>(contatos);
    }

}
