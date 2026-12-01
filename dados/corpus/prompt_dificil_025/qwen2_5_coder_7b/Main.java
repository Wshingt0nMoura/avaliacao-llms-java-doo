public class Main {
    public static void main(String[] args) {
        Veiculo carro = new Carro("Ford", "Mustang", 2020, 50);
        Veiculo moto = new Moto("Harley-Davidson", "Street Glide", 2021, 800);

        System.out.println("Consumo do carro: " + carro.calcularConsumo(100) + " litros");
        System.out.println("Consumo da moto: " + moto.calcularConsumo(100) + " litros");
    }
}
