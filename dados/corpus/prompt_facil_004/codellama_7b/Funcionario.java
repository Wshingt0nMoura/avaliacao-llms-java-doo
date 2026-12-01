import java.util.Scanner;

public class Funcionario {
    private String nome;
    private String cargo;
    private double salario;

    public Funcionario(String nome, String cargo, double salario) {
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
    }

    public void aplicarReajuste(double porcentagem) {
        if (porcentagem >= 0) {
            this.salario += this.salario * porcentagem / 100;
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o nome do funcionário 1: ");
        String nome1 = scanner.nextLine();
        System.out.print("Informe o cargo do funcionário 1: ");
        String cargo1 = scanner.nextLine();
        System.out.print("Informe o salário do funcionário 1: ");
        double salario1 = scanner.nextDouble();

        System.out.print("Informe o nome do funcionário 2: ");
        String nome2 = scanner.nextLine();
        System.out.print("Informe o cargo do funcionário 2: ");
        String cargo2 = scanner.nextLine();
        System.out.print("Informe o salário do funcionário 2: ");
        double salario2 = scanner.nextDouble();

        Funcionario funcionario1 = new Funcionario(nome1, cargo1, salario1);
        Funcionario funcionario2 = new Funcionario(nome2, cargo2, salario2);

        System.out.println("Salário antes do reajuste:");
        System.out.println("Funcionário 1: " + funcionario1.getSalario());
        System.out.println("Funcionário 2: " + funcionario2.getSalario());

        System.out.print("Informe a porcentagem de reajuste (em %): ");
        double porcentagem = scanner.nextDouble();

        funcionario1.aplicarReajuste(porcentagem);
        funcionario2.aplicarReajuste(porcentagem);

        System.out.println("Salário após o reajuste:");
        System.out.println("Funcionário 1: " + funcionario1.getSalario());
        System.out.println("Funcionário 2: " + funcionario2.getSalario());
    }
}
