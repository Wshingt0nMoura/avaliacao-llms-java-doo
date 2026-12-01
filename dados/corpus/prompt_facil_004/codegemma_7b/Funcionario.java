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
        if (porcentagem < 0) {
            throw new IllegalArgumentException("A porcentagem de reajuste não pode ser negativa.");
        }
        this.salario *= (1 + porcentagem / 100);
    }

    public double getSalario() {
        return salario;
    }

    public static void main(String[] args) {
        Funcionario funcionario1 = new Funcionario("João", "Programador", 5000.0);
        Funcionario funcionario2 = new Funcionario("Maria", "Analista", 4000.0);

        System.out.println("Salário antes do reajuste:");
        System.out.println("João: " + funcionario1.getSalario());
        System.out.println("Maria: " + funcionario2.getSalario());

        funcionario1.aplicarReajuste(10.0);
        funcionario2.aplicarReajuste(5.0);

        System.out.println("\nSalário depois do reajuste:");
        System.out.println("João: " + funcionario1.getSalario());
        System.out.println("Maria: " + funcionario2.getSalario());
    }
}
