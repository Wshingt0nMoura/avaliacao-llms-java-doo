import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe a marca do veículo: ");
        String marca = scanner.nextLine();

        System.out.print("Informe o modelo do veículo: ");
        String modelo = scanner.nextLine();

        System.out.print("Informe o ano do veículo: ");
        int ano = scanner.nextInt();

        System.out.print("Informe o consumo de combustível do veículo (em litros): ");
        double consumoCombustivel = scanner.nextDouble();

        Veiculo veiculo = null;
        if (marca.equals("carro")) {
            veiculo = new Carro(marca, modelo, ano, consumoCombustivel);
        } else if (marca.equals("moto")) {
            veiculo = new Moto(marca, modelo, ano, consumoCombustivel);
        }

        System.out.println("O consumo de combustível do veículo é: " + veiculo.calcularConsumo());
    }
}
