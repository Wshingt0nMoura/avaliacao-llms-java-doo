public class Main {
    public static void main(String[] args) {
        FuncionarioCLT funcionarioCLT = new FuncionarioCLT("João", 5000, 500);
        FuncionarioPJ funcionarioPJ = new FuncionarioPJ("Maria", 10000, 0.2);

        System.out.println("Remuneração final do funcionário CLT: " + funcionarioCLT.calcularRemuneracaoFinal());
        System.out.println("Remuneração final do funcionário PJ: " + funcionarioPJ.calcularRemuneracaoFinal());
    }
}
