public class Aluno {
    private String nome;
    private String matricula;
    private double[] notas;

    public Aluno(String nome, String matricula, double[] notas) {
        this.nome = nome;
        this.matricula = matricula;
        this.notas = notas;
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public double[] getNotas() {
        return notas;
    }

    public double calcularMedia() {
        if (notas == null || notas.length != 3) {
            throw new IllegalArgumentException("O aluno deve ter três notas.");
        }
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / 3;
    }

    public boolean isAprovado() {
        return calcularMedia() >= 7;
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "nome='" + nome + '\'' +
                ", matricula='" + matricula + '\'' +
                ", notas=" + Arrays.toString(notas) +
                ", media=" + calcularMedia() +
                ", aprovado=" + isAprovado() +
                '}';
    }

}
