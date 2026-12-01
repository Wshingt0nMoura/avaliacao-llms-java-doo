class Aluno {
    private String nome;
    private int matrícula;
    private double nota1;
    private double nota2;
    private double nota3;

    public Aluno(String nome, int matrícula, double nota1, double nota2, double nota3) {
        this.nome = nome;
        this.matrícula = matrícula;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }

    public double calcularMédia() {
        return (nota1 + nota2 + nota3) / 3;
    }

    public boolean foiAprovado() {
        return calcularMédia() >= 7;
    }

    public String toString() {
        return "Nome: " + nome + "\nMatrícula: " + matrícula + "\nNota 1: " + nota1 + "\nNota 2: " + nota2 + "\nNota 3: " + nota3 + "\nMédia: " + calcularMédia() + "\nAprovado: " + foiAprovado();
    }
}
