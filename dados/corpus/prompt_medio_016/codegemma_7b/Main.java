public class Main {

    public static void main(String[] args) {
        Agenda agenda = new Agenda();

        agenda.adicionarContato(new Contato("João", "123456789", "joao@email.com"));
        agenda.adicionarContato(new Contato("Maria", "987654321", "maria@email.com"));

        List<Contato> contatos = agenda.pesquisarContatos("João");
        for (Contato contato : contatos) {
            System.out.println(contato.getNome());
        }
    }
}
