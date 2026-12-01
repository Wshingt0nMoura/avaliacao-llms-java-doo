public class Carro extends Veiculo {
    private int capacidadeTanque;

    public Carro(String marca, String modelo, int ano, int capacidadeTanque) {
        super(marca, modelo, ano);
        this.capacidadeTanque = capacidadeTanque;
    }

    @Override
    public double calcularConsumo(double distancia) {
        return distancia / capacidadeTanque;
    }
}
