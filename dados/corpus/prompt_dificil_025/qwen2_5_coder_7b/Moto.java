public class Moto extends Veiculo {
    private int cilindrada;

    public Moto(String marca, String modelo, int ano, int cilindrada) {
        super(marca, modelo, ano);
        this.cilindrada = cilindrada;
    }

    @Override
    public double calcularConsumo(double distancia) {
        return distancia / (cilindrada * 0.01);
    }
}
