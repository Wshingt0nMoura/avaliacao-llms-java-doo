package estacionamento;

class Veiculo {
    private String placa;
    private String modelo;
    private int horarioEntrada;

    public Veiculo(String placa, String modelo, int horarioEntrada) {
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

    public int getHorarioEntrada() {
        return horarioEntrada;
    }
}
