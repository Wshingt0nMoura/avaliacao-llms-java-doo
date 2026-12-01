class Disciplina {

    private String nome;
    private List<Double> notas;

    public Disciplina(String nome) {
        this.nome = nome;
        notas = new ArrayList<>();
    }

    public void adicionarNota(Aluno aluno, double nota) {
        notas.add(nota);
        aluno.adicionarDisciplina(this);
    }

    public double calcularMedia(Aluno aluno) {
        return notas.stream().mapToDouble(Double::doubleValue).average().orElse(0);
    }
}
