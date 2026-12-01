public class Main {
    public static void main(String[] args) {
        try {
            Retangulo retangulo1 = new Retangulo(5, 3);
            System.out.println("Retângulo 1 - Largura: " + retangulo1.getLargura() + ", Altura: " + retangulo1.getAltura());
            System.out.println("Área: " + retangulo1.calcularArea());
            System.out.println("Perímetro: " + retangulo1.calcularPerimetro());

            Retangulo retangulo2 = new Retangulo(7, 4);
            System.out.println("\nRetângulo 2 - Largura: " + retangulo2.getLargura() + ", Altura: " + retangulo2.getAltura());
            System.out.println("Área: " + retangulo2.calcularArea());
            System.out.println("Perímetro: " + retangulo2.calcularPerimetro());
        } catch (IllegalArgumentException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }
}
