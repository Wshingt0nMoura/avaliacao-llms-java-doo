import java.util.ArrayList;
import java.util.List;

class SistemaEscolar {
    private List<Aluno> alunos;

    public SistemaEscolar() {
        this.alunos = new ArrayList<>();
    }

    public void cadastrarAluno(Aluno aluno) {
        alunos.add(aluno);
    }

    public void adicionarNota(String nomeAluno, String nomeDisciplina, double nota) {
        Aluno aluno = encontrarAluno(nomeAluno);
        Disciplina disciplina = aluno.encontrarDisciplina(nomeDisciplina);
        disciplina.adicionarNota(nota);
    }

    public double calcularMedia(String nomeAluno, String nomeDisciplina) {
        Aluno aluno = encontrarAluno(nomeAluno);
        return aluno.calcularMedia(nomeDisciplina);
    }

    public String getSituacao(String nomeAluno, String nomeDisciplina) {
        Aluno aluno = encontrarAluno(nomeAluno);
        return aluno.getSituacao(nomeDisciplina);
    }

    private Aluno encontrarAluno(String nomeAluno) {
        for (Aluno aluno : alunos) {
            if (aluno.getNome().equalsIgnoreCase(nomeAluno)) {
                return aluno;
            }
        }
        throw new IllegalArgumentException("Aluno não encontrado");
    }

    private Disciplina encontrarDisciplina(Aluno aluno, String nomeDisciplina) {
        for (Disciplina disciplina : aluno.getDisciplinas()) {
            if (disciplina.getNome().equalsIgnoreCase(nomeDisciplina)) {
                return disciplina;
            }
        }
        throw new IllegalArgumentException("Disciplina não encontrada");
    }
}
