public class Veiculo {

    private String placa;
    private String modelo;
    private String horarioEntrada;

    public Veiculo(String placa, String modelo, String horarioEntrada) {
        this.placa = placa;
        this.modelo = modelo;
        this.horarioEntrada = horarioEntrada;
    }

    public String getPlaca() {
        return placa;
    }

    public String getModelo() {
        return modelo;
    }

    public String getHorarioEntrada() {
        return horarioEntrada;
    }
}
