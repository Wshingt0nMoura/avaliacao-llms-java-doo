public class Veiculo {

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

    public void acelerar(int aceleracao) {
        if (aceleracao > 0) {
            this.velocidadeAtual += aceleracao;
        }
    }

    public void frear(int frenagem) {
        if (frenagem > 0) {
            this.velocidadeAtual -= frenagem;
        }
    }

    public int getVelocidadeAtual() {
        return velocidadeAtual;
    }
}
