public class Main {
    public static void main(String[] args) {
        Funcionario funcionario1 = new Funcionario("João Silva", "Desenvolvedor", 5000.0);
        Funcionario funcionario2 = new Funcionario("Maria Oliveira", "Analista", 4000.0);

        System.out.println("Salários antes dos reajustes:");
        System.out.println(funcionario1);
        System.out.println(funcionario2);

        funcionario1.aplicarReajuste(10);
        funcionario2.aplicarReajuste(15);

        System.out.println("\nSalários após os reajustes:");
        System.out.println(funcionario1);
        System.out.println(funcionario2);
    }
}
