// Classe Principal
public class Principal {
    public static void main(String[] args) {
        List<FormaGeometrica> formas = new ArrayList<>();

        formas.add(new Circulo(5));
        formas.add(new Retangulo(10, 5));
        formas.add(new Triangulo(10, 5));

        for (FormaGeometrica forma : formas) {
            System.out.println("Área da forma: " + forma.calcularArea());
        }
    }
}
