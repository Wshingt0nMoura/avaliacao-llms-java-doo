package estacionamento;

import java.util.ArrayList;
import java.util.List;

public class Estacionamento {
    private List<Veiculo> veiculos = new ArrayList<>();
    private int capacidadeMaxima = 10;

    public void registrarEntrada(Veiculo veiculo) {
        if (veiculos.size() < capacidadeMaxima) {
            veiculos.add(veiculo);
        } else {
            throw new IllegalStateException("O estacionamento está lotado");
        }
    }

    public void registrarSaida(Veiculo veiculo) {
        if (veiculos.contains(veiculo)) {
            veiculos.remove(veiculo);
        } else {
            throw new IllegalArgumentException("O veículo não está estacionado");
        }
    }

    public int getQuantidadeVagasOcupadas() {
        return veiculos.size();
    }

    public static void main(String[] args) {
        Estacionamento estacionamento = new Estacionamento();

        Veiculo veiculo1 = new Veiculo("ABC-1234", "Ford", 10);
        Veiculo veiculo2 = new Veiculo("XYZ-9876", "Chevrolet", 12);

        estacionamento.registrarEntrada(veiculo1);
        estacionamento.registrarEntrada(veiculo2);

        System.out.println("Quantidade de vagas ocupadas: " + estacionamento.getQuantidadeVagasOcupadas());

        estacionamento.registrarSaida(veiculo1);

        System.out.println("Quantidade de vagas ocupadas: " + estacionamento.getQuantidadeVagasOcupadas());
    }
}
