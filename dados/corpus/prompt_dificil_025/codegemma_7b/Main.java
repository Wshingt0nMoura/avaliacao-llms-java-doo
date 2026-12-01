public class Main {

    public static void main(String[] args) {
        Veiculo carro = new Carro("Ford", "Fiesta", 2023, 10.5);
        Veiculo moto = new Moto("Honda", "CG 160", 2022, 0.25);

        System.out.println("Consumo do carro: " + carro.calcularConsumo());
        System.out.println("Consumo da moto: " + moto.calcularConsumo());
    }
}
