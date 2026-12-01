class Veiculo {
    private String marca;
    private String modelo;
    private int ano;
    private int velocidadeAtual;

    public Veiculo(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.velocidadeAtual = 0;
    }

    public void acelerar() {
        if (velocidadeAtual >= 0) {
            velocidadeAtual++;
        }
    }

    public void frear() {
        if (velocidadeAtual > 0) {
            velocidadeAtual--;
        }
    }

    public int getVelocidadeAtual() {
        return velocidadeAtual;
    }

    public void setVelocidadeAtual(int velocidadeAtual) {
        if (velocidadeAtual >= 0) {
            this.velocidadeAtual = velocidadeAtual;
        }
    }
}
