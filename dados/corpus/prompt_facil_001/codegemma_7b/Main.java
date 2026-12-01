public class Main {

    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("João", "12345", 8, 7, 9);
        Aluno aluno2 = new Aluno("Maria", "56789", 6, 5, 4);

        System.out.println("Nome: " + aluno1.getNome());
        System.out.println("Matrícula: " + aluno1.getMatricula());
        System.out.println("Média: " + aluno1.calcularMedia());
        System.out.println("Aprovado: " + aluno1.isAprovado());

        System.out.println("\nNome: " + aluno2.getNome());
        System.out.println("Matrícula: " + aluno2.getMatricula());
        System.out.println("Média: " + aluno2.calcularMedia());
        System.out.println("Aprovado: " + aluno2.isAprovado());
    }
}
