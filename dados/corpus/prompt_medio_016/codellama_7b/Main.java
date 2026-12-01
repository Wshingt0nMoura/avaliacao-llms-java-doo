package br.com.agenda;

public class Main {
    public static void main(String[] args) {
        Agenda agenda = new Agenda();

        Contato contato1 = new Contato("João", "111111111", "joao@email.com");
        Contato contato2 = new Contato("Maria", "222222222", "maria@email.com");
        Contato contato3 = new Contato("José", "333333333", "jose@email.com");

        agenda.adicionarContato(contato1);
        agenda.adicionarContato(contato2);
        agenda.adicionarContato(contato3);

        System.out.println("Lista de contatos:");
        for (Contato contato : agenda.listarContatos()) {
            System.out.println(contato);
        }

        System.out.println("Pesquisando contato por telefone:");
        Contato contatoPesquisado = agenda.pesquisarContato("222222222");
        if (contatoPesquisado != null) {
            System.out.println(contatoPesquisado);
        } else {
            System.out.println("Contato não encontrado.");
        }

        System.out.println("Removendo contato:");
        agenda.removerContato(contato2);

        System.out.println("Lista de contatos:");
        for (Contato contato : agenda.listarContatos()) {
            System.out.println(contato);
        }
    }
}
