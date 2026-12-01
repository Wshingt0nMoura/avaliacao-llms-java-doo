import java.util.ArrayList;
import java.util.List;

class Aluno {
    private String nome;
    private List<Disciplina> disciplinas;

    public Aluno(String nome) {
        this.nome = nome;
        this.disciplinas = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public List<Disciplina> getDisciplinas() {
        return disciplinas;
    }

    public void adicionarDisciplina(Disciplina disciplina) {
        disciplinas.add(disciplina);
    }

    public void removerDisciplina(Disciplina disciplina) {
        disciplinas.remove(disciplina);
    }

    public double calcularMedia(String nomeDisciplina) {
        for (Disciplina disciplina : disciplinas) {
            if (disciplina.getNome().equalsIgnoreCase(nomeDisciplina)) {
                return disciplina.calcularMedia();
            }
        }
        throw new IllegalArgumentException("Disciplina não encontrada");
    }

    public String getSituacao(String nomeDisciplina) {
        double media = calcularMedia(nomeDisciplina);
        return media >= 7 ? "Aprovado" : "Reprovado";
    }
}
