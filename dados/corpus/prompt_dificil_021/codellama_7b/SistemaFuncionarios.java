package br.com.exemplo;

import java.util.ArrayList;
import java.util.List;

public class SistemaFuncionarios {
    private List<Funcionario> funcionarios;

    public SistemaFuncionarios() {
        this.funcionarios = new ArrayList<>();
    }

    public void cadastrarFuncionario(Funcionario funcionario) {
        this.funcionarios.add(funcionario);
    }

    public void imprimirRemuneracoes() {
        for (Funcionario funcionario : this.funcionarios) {
            System.out.println(funcionario.getNome() + ": " + funcionario.calcularRemuneracao());
        }
    }

    public static void main(String[] args) {
        SistemaFuncionarios sistema = new SistemaFuncionarios();

        FuncionarioCLT funcionarioCLT = new FuncionarioCLT("João", 1000);
        sistema.cadastrarFuncionario(funcionarioCLT);

        FuncionarioPJ funcionarioPJ = new FuncionarioPJ("Maria", 2000);
        sistema.cadastrarFuncionario(funcionarioPJ);

        sistema.imprimirRemuneracoes();
    }
}
