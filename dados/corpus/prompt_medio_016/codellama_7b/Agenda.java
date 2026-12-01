package br.com.agenda;

import java.util.ArrayList;
import java.util.List;

public class Agenda {
    private List<Contato> contatos;

    public Agenda() {
        contatos = new ArrayList<>();
    }

    public void adicionarContato(Contato contato) {
        if (!contatos.contains(contato)) {
            contatos.add(contato);
        }
    }

    public void removerContato(Contato contato) {
        contatos.remove(contato);
    }

    public Contato pesquisarContato(String telefone) {
        for (Contato contato : contatos) {
            if (contato.getTelefone().equals(telefone)) {
                return contato;
            }
        }
        return null;
    }

    public List<Contato> listarContatos() {
        return contatos;
    }
}
