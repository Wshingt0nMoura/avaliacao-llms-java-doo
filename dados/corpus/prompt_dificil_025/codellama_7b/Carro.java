class Carro extends Veiculo {
    private double consumoCombustivel;

    public Carro(String marca, String modelo, int ano, double consumoCombustivel) {
        super(marca, modelo, ano);
        this.consumoCombustivel = consumoCombustivel;
    }

    @Override
    public double calcularConsumo() {
        return consumoCombustivel;
    }
}
