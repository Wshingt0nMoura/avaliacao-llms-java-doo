public class Main {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Gerente("João", 5000, 5));
        funcionarios.add(new Desenvolvedor("Maria", 3000, 3));
        funcionarios.add(new Estagiario("Pedro", 1000, 20));

        for (Funcionario funcionario : funcionarios) {
            System.out.println(funcionario + ", Bonificação: " + funcionario.calcularBonificacao());
        }
    }
}
