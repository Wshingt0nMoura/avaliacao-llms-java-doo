public class Transportadora {
    public static void calcularCustos(Transportavel[] transportes) {
        for (Transportavel transporte : transportes) {
            transporte.apresentarInformacoes();
            System.out.println("Custo do transporte: " + transporte.calcularCusto());
        }
    }

}
