public class Main {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Gerente("João", 5000));
        funcionarios.add(new Desenvolvedor("Maria", 4000));
        funcionarios.add(new Estagiario("Pedro", 2000));

        for (Funcionario funcionario : funcionarios) {
            System.out.println(funcionario.getNome() + " - Bonificação: " + funcionario.calcularBonificacao());
        }
    }
}
