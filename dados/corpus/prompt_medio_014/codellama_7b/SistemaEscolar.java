// Classe SistemaEscolar
public class SistemaEscolar {
    private List<Aluno> alunos = new ArrayList<>();
    private List<Disciplina> disciplinas = new ArrayList<>();

    public void cadastrarAluno(Aluno aluno) {
        alunos.add(aluno);
    }

    public void cadastrarDisciplina(Disciplina disciplina) {
        disciplinas.add(disciplina);
    }

    public void adicionarNota(Aluno aluno, Disciplina disciplina, float nota) {
        Disciplina disciplinaEncontrada = buscarDisciplina(disciplina);
        if (disciplinaEncontrada != null) {
            Aluno alunoEncontrado = buscarAluno(aluno);
            if (alunoEncontrado != null) {
                disciplinaEncontrada.adicionarNota(nota);
            } else {
                System.out.println("Aluno não encontrado");
            }
        } else {
            System.out.println("Disciplina não encontrada");
        }
    }

    public void calcularMedia(Aluno aluno, Disciplina disciplina) {
        Disciplina disciplinaEncontrada = buscarDisciplina(disciplina);
        if (disciplinaEncontrada != null) {
            Aluno alunoEncontrado = buscarAluno(aluno);
            if (alunoEncontrado != null) {
                disciplinaEncontrada.calcularMedia();
            } else {
                System.out.println("Aluno não encontrado");
            }
        } else {
            System.out.println("Disciplina não encontrada");
        }
    }

    public void consultarSituacao(Aluno aluno, Disciplina disciplina) {
        Disciplina disciplinaEncontrada = buscarDisciplina(disciplina);
        if (disciplinaEncontrada != null) {
            Aluno alunoEncontrado = buscarAluno(aluno);
            if (alunoEncontrado != null) {
                disciplinaEncontrada.consultarSituacao();
            } else {
                System.out.println("Aluno não encontrado");
            }
        } else {
            System.out.println("Disciplina não encontrada");
        }
    }

    private Disciplina buscarDisciplina(Disciplina disciplina) {
        for (Disciplina disciplinaAtual : disciplinas) {
            if (disciplinaAtual.getNome().equals(disciplina.getNome())) {
                return disciplinaAtual;
            }
        }
        return null;
    }

    private Aluno buscarAluno(Aluno aluno) {
        for (Aluno alunoAtual : alunos) {
            if (alunoAtual.getMatricula() == aluno.getMatricula()) {
                return alunoAtual;
            }
        }
        return null;
    }
}
