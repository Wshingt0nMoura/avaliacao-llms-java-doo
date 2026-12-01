import java.util.List;

public class Main {
    public static void main(String[] args) {
        Agenda agenda = new Agenda();
        try {
            agenda.adicionarContato(new Contato("João", "123456789", "joao@example.com"));
            agenda.adicionarContato(new Contato("Maria", "987654321", "maria@example.com"));
            System.out.println("Contato adicionado com sucesso");

            Contato contato = agenda.pesquisarContato("123456789");
            if (contato != null) {
                System.out.println("Contato encontrado: " + contato);
            } else {
                System.out.println("Contato não encontrado");
            }

            agenda.removerContato("123456789");
            System.out.println("Contato removido com sucesso");

            List<Contato> listaContatos = agenda.listarContatos();
            System.out.println("Lista de contatos:");
            for (Contato c : listaContatos) {
                System.out.println(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
