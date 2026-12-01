public class Main {
    public static void main(String[] args) {
        // Demonstração da conversão de Celsius para Fahrenheit
        double celsius = 25;
        double fahrenheit = ConversorTemperatura.celsiusParaFahrenheit(celsius);
        System.out.println(celsius + "°C é igual a " + fahrenheit + "°F");

        // Demonstração da conversão de Fahrenheit para Celsius
        fahrenheit = 77;
        celsius = ConversorTemperatura.fahrenheitParaCelsius(fahrenheit);
        System.out.println(fahrenheit + "°F é igual a " + celsius + "°C");
    }
}
