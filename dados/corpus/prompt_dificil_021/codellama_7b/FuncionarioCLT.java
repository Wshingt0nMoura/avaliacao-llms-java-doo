package br.com.exemplo;

class FuncionarioCLT extends Funcionario {
    private double horasTrabalhadas;

    public FuncionarioCLT(String nome, double salarioBase, double horasTrabalhadas) {
        super(nome, salarioBase);
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public double getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public void setHorasTrabalhadas(double horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }

    @Override
    public double calcularRemuneracao() {
        return getSalarioBase() + (getHorasTrabalhadas() * 20);
    }
}
