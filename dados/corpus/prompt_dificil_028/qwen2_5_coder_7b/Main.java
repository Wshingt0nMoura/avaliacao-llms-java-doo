public class Main {
    public static void main(String[] args) {
        Transportavel[] transportes = {
            new Caminhao("Scania", 10, 1000),
            new Navio("Titanic", 1000, 10000),
            new Aviao("Boeing 747", 300, 5000)
        };

        Transportadora.calcularCustos(transportes);
    }
}
