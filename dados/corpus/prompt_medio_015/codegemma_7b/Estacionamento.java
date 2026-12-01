public class Estacionamento {

    private Veiculo[] vagas;
    private int capacidadeMaxima;
    private int vagasOcupadas;

    public Estacionamento(int capacidadeMaxima) {
        this.capacidadeMaxima = capacidadeMaxima;
        vagas = new Veiculo[capacidadeMaxima];
    }

    public void registrarEntrada(Veiculo veiculo) throws Exception {
        if (vagasOcupadas == capacidadeMaxima) {
            throw new Exception("Estacionamento cheio.");
        }
        vagas[vagasOcupadas] = veiculo;
        vagasOcupadas++;
    }

    public void registrarSaida(String placa) throws Exception {
        for (int i = 0; i < vagasOcupadas; i++) {
            if (vagas[i].getPlaca().equals(placa)) {
                vagas[i] = null;
                vagasOcupadas--;
                return;
            }
        }
        throw new Exception("Veículo não encontrado no estacionamento.");
    }

    public int getVagasOcupadas() {
        return vagasOcupadas;
    }
}
