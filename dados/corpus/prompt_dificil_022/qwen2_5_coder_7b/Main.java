import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<FormaGeometrica> formas = new ArrayList<>();
        formas.add(new Circulo(5));
        formas.add(new Retangulo(4, 6));
        formas.add(new Triangulo(3, 7));

        for (FormaGeometrica forma : formas) {
            System.out.println("Área da forma: " + forma.calcularArea());
        }
    }
}
