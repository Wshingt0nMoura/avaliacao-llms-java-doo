public class Retangulo {
    private double largura;
    private double altura;

    public Retangulo(double largura, double altura) throws IllegalArgumentException {
        if (largura <= 0 || altura <= 0) {
            throw new IllegalArgumentException("As dimensões devem ser maiores que zero.");
        }
        this.largura = largura;
        this.altura = altura;
    }

    public double calcularArea() {
        return largura * altura;
    }

    public double calcularPerimetro() {
        return 2 * (largura + altura);
    }

    public double getLargura() {
        return largura;
    }

    public void setLargura(double largura) throws IllegalArgumentException {
        if (largura <= 0) {
            throw new IllegalArgumentException("A largura deve ser maior que zero.");
        }
        this.largura = largura;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) throws IllegalArgumentException {
        if (altura <= 0) {
            throw new IllegalArgumentException("A altura deve ser maior que zero.");
        }
        this.altura = altura;
    }

}
