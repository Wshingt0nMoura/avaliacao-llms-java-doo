public class Main {
    public static void main(String[] args) {
        double[] notas1 = {8.5, 7.0, 9.0};
        Aluno aluno1 = new Aluno("João Silva", "12345", notas1);
        System.out.println(aluno1);

        double[] notas2 = {5.0, 6.0, 7.0};
        Aluno aluno2 = new Aluno("Maria Oliveira", "67890", notas2);
        System.out.println(aluno2);
    }
}
