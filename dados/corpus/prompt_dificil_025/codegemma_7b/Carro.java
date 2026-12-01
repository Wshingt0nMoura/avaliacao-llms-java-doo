class Carro extends Veiculo {

    private double consumoPorLitro;

    public Carro(String marca, String modelo, int ano, double consumoPorLitro) {
        super(marca, modelo, ano);
        this.consumoPorLitro = consumoPorLitro;
    }

    @Override
    public double calcularConsumo() {
        return consumoPorLitro;
    }
}
