public class ConversorTemperatura {

    private static final double FAHRENHEIT_CONVERSAO_FACTOR = 9.0 / 5.0;
    private static final double CELSIUS_CONVERSAO_FACTOR = 5.0 / 9.0;

    public static double celsiusParaFahrenheit(double temperaturaCelsius) {
        return (temperaturaCelsius * FAHRENHEIT_CONVERSAO_FACTOR) + 32.0;
    }

    public static double fahrenheitParaCelsius(double temperaturaFahrenheit) {
        return (temperaturaFahrenheit - 32.0) * CELSIUS_CONVERSAO_FACTOR;
    }

    public static void main(String[] args) {
        double temperaturaCelsius = 25.0;
        double temperaturaFahrenheit = 77.0;

        System.out.println("Celsius para Fahrenheit: " + celsiusParaFahrenheit(temperaturaCelsius));
        System.out.println("Fahrenheit para Celsius: " + fahrenheitParaCelsius(temperaturaFahrenheit));
    }
}
