public class Agenda {

    private List<Contato> contatos;

    public Agenda() {
        contatos = new ArrayList<>();
    }

    public void adicionarContato(Contato contato) {
        if (contatos.stream().anyMatch(c -> c.getTelefone().equals(contato.getTelefone()))) {
            throw new IllegalArgumentException("Já existe um contato com esse telefone.");
        }
        contatos.add(contato);
    }

    public void removerContato(Contato contato) {
        contatos.remove(contato);
    }

    public List<Contato> pesquisarContatos(String nome) {
        return contatos.stream().filter(c -> c.getNome().contains(nome)).collect(Collectors.toList());
    }

    public List<Contato> listarContatos() {
        return contatos;
    }
}
