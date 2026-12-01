import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SistemaEscolar sistema = new SistemaEscolar();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1. Cadastrar Aluno");
            System.out.println("2. Adicionar Nota");
            System.out.println("3. Calcular Média");
            System.out.println("4. Consultar Situação");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome do Aluno: ");
                    String nomeAluno = scanner.nextLine();
                    sistema.cadastrarAluno(new Aluno(nomeAluno));
                    break;
                case 2:
                    System.out.print("Nome do Aluno: ");
                    nomeAluno = scanner.nextLine();
                    System.out.print("Nome da Disciplina: ");
                    String nomeDisciplina = scanner.nextLine();
                    System.out.print("Nota: ");
                    double nota = scanner.nextDouble();
                    scanner.nextLine();
                    sistema.adicionarNota(nomeAluno, nomeDisciplina, nota);
                    break;
                case 3:
                    System.out.print("Nome do Aluno: ");
                    nomeAluno = scanner.nextLine();
                    System.out.print("Nome da Disciplina: ");
                    nomeDisciplina = scanner.nextLine();
                    double media = sistema.calcularMedia(nomeAluno, nomeDisciplina);
                    System.out.printf("Média: %.2f\n", media);
                    break;
                case 4:
                    System.out.print("Nome do Aluno: ");
                    nomeAluno = scanner.nextLine();
                    System.out.print("Nome da Disciplina: ");
                    nomeDisciplina = scanner.nextLine();
                    String situacao = sistema.getSituacao(nomeAluno, nomeDisciplina);
                    System.out.println("Situação: " + situacao);
                    break;
                case 5:
                    System.out.println("Saindo...");
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}
