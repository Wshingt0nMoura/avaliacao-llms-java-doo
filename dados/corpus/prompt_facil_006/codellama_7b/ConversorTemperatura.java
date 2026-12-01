import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe a temperatura em Celsius: ");
        double celsius = scanner.nextDouble();

        System.out.println("A temperatura em Fahrenheit é: " + ConversorTemperatura.celsiusParaFahrenheit(celsius));

        System.out.print("Informe a temperatura em Fahrenheit: ");
        double fahrenheit = scanner.nextDouble();

        System.out.println("A temperatura em Celsius é: " + ConversorTemperatura.fahrenheitParaCelsius(fahrenheit));
    }

    public static double celsiusParaFahrenheit(double celsius) {
        return (celsius * 9/5) + 32;
    }

    public static double fahrenheitParaCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5/9;
    }
}
