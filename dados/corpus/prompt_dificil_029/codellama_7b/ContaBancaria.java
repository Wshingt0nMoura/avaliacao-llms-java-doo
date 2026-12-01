public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double valor) {
        if (valor < 0) {
            throw new DepositoNegativoException("O valor do depósito não pode ser negativo");
        }
        this.saldo += valor;
    }

    public void sacar(double valor) {
        if (valor > this.saldo) {
            throw new SaldoInsuficienteException("O valor do saque ultrapassa o saldo disponível");
        }
        this.saldo -= valor;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public String getTitular() {
        return this.titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("João", 1000);
        try {
            conta.depositar(500);
            conta.sacar(1500);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Saldo insuficiente: " + e.getMessage());
        } catch (DepositoNegativoException e) {
            System.out.println("Depósito negativo: " + e.getMessage());
        }
        System.out.println("Saldo atual: " + conta.getSaldo());
    }
}
