public class SistemaEscolar {

    private List<Aluno> alunos;
    private List<Disciplina> disciplinas;

    public SistemaEscolar() {
        alunos = new ArrayList<>();
        disciplinas = new ArrayList<>();
    }

    public void cadastrarAluno(Aluno aluno) {
        alunos.add(aluno);
    }

    public void adicionarNota(Aluno aluno, Disciplina disciplina, double nota) {
        disciplina.adicionarNota(aluno, nota);
    }

    public double calcularMedia(Aluno aluno, Disciplina disciplina) {
        return disciplina.calcularMedia(aluno);
    }

    public String consultarSituacao(Aluno aluno, Disciplina disciplina) {
        double media = calcularMedia(aluno, disciplina);
        if (media >= 7) {
            return "Aprovado";
        } else {
            return "Reprovado";
        }
    }
}
