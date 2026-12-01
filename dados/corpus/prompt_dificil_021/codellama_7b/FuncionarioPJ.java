package br.com.exemplo;

class FuncionarioPJ extends Funcionario {
    private double valorVendas;

    public FuncionarioPJ(String nome, double salarioBase, double valorVendas) {
        super(nome, salarioBase);
        this.valorVendas = valorVendas;
    }

    public double getValorVendas() {
        return valorVendas;
    }

    public void setValorVendas(double valorVendas) {
        this.valorVendas = valorVendas;
    }

    @Override
    public double calcularRemuneracao() {
        return getSalarioBase() + (getValorVendas() * 0.1);
    }
}
