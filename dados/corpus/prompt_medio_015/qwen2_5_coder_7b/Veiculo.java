import java.time.LocalDateTime;

class Veiculo {
    private String placa;
    private String modelo;
    private LocalDateTime horarioEntrada;

    public Veiculo(String placa, String modelo) {
        this.placa = placa;
        this.modelo = modelo;
        this.horarioEntrada = LocalDateTime.now();
    }

    public String getPlaca() {
        return placa;
    }

    public String getModelo() {
        return modelo;
    }

    public LocalDateTime getHorarioEntrada() {
        return horarioEntrada;
    }

    @Override
    public String toString() {
        return "Veiculo{" +
                "placa='" + placa + '\'' +
                ", modelo='" + modelo + '\'' +
                ", horarioEntrada=" + horarioEntrada +
                '}';
    }
}
