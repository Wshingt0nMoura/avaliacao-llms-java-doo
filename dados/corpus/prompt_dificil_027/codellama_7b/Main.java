import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Gerente("João", 5000, 0.1));
        funcionarios.add(new Desenvolvedor("Maria", 4000, 3));
        funcionarios.add(new Estagiario("Pedro", 3000, 6));

        for (Funcionario funcionario : funcionarios) {
            System.out.println(funcionario.getNome() + " - " + funcionario.calcularBonificacao());
        }
    }
}
