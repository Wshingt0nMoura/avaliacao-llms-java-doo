import java.util.ArrayList;
import java.util.List;

class Estacionamento {
    private List<Veiculo> veiculos;
    private int capacidadeMaxima;

    public Estacionamento(int capacidadeMaxima) {
        this.capacidadeMaxima = capacidadeMaxima;
        this.veiculos = new ArrayList<>();
    }

    public boolean registrarEntrada(Veiculo veiculo) {
        if (veiculos.size() >= capacidadeMaxima) {
            throw new IllegalStateException("Estacionamento cheio");
        }
        veiculos.add(veiculo);
        return true;
    }

    public boolean registrarSaida(String placa) {
        for (Veiculo veiculo : veiculos) {
            if (veiculo.getPlaca().equals(placa)) {
                veiculos.remove(veiculo);
                return true;
            }
        }
        throw new IllegalArgumentException("Veículo não encontrado");
    }

    public int getQuantidadeVagasOcupadas() {
        return veiculos.size();
    }

    public int getCapacidadeMaxima() {
        return capacidadeMaxima;
    }
}
