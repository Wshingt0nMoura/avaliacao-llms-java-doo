public class Retangulo {

    private double largura;
    private double altura;

    public Retangulo(double largura, double altura) throws Exception {
        if (largura <= 0 || altura <= 0) {
            throw new Exception("As dimensões do retângulo devem ser maiores que zero.");
        }
        this.largura = largura;
        this.altura = altura;
    }

    public double getArea() {
        return largura * altura;
    }

    public double getPerimetro() {
        return 2 * (largura + altura);
    }

    public static void main(String[] args) {
        try {
            Retangulo retangulo1 = new Retangulo(5, 3);
            Retangulo retangulo2 = new Retangulo(7, 4);

            System.out.println("Área do retângulo 1: " + retangulo1.getArea());
            System.out.println("Perímetro do retângulo 1: " + retangulo1.getPerimetro());

            System.out.println("Área do retângulo 2: " + retangulo2.getArea());
            System.out.println("Perímetro do retângulo 2: " + retangulo2.getPerimetro());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
