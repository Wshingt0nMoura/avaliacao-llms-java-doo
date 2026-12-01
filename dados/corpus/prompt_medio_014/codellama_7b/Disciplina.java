// Classe Disciplina
public class Disciplina {
    private String nome;
    private List<Aluno> alunos = new ArrayList<>();

    public Disciplina(String nome) {
        this.nome = nome;
    }

    public void adicionarAluno(Aluno aluno) {
        alunos.add(aluno);
    }

    public void removerAluno(Aluno aluno) {
        alunos.remove(aluno);
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public String getNome() {
        return nome;
    }
}
