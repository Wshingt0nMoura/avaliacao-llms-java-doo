// Classe abstrata FormaGeometrica
public abstract class FormaGeometrica {
    private double area;

    public abstract double calcularArea();

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }
}
