public class Main {
    public static void main(String[] args) {
        Funcionario funcionarioCLT = new FuncionarioCLT("João", 3000, 500);
        Funcionario funcionarioPJ = new FuncionarioPJ("Maria", 4000, 0.15);

        System.out.println("Funcionário CLT: " + funcionarioCLT.getNome() + ", Salário Final: " + funcionarioCLT.calcularRemuneracaoFinal());
        System.out.println("Funcionário PJ: " + funcionarioPJ.getNome() + ", Salário Final: " + funcionarioPJ.calcularRemuneracaoFinal());
    }
}
