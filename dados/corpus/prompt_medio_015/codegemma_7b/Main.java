public class Main {

    public static void main(String[] args) throws Exception {
        Estacionamento estacionamento = new Estacionamento(10);

        Veiculo veiculo1 = new Veiculo("ABC1234", "Gol", "10:00");
        Veiculo veiculo2 = new Veiculo("DEF5678", "Civic", "10:30");

        estacionamento.registrarEntrada(veiculo1);
        estacionamento.registrarEntrada(veiculo2);

        System.out.println("Vagas ocupadas: " + estacionamento.getVagasOcupadas());

        estacionamento.registrarSaida("ABC1234");

        System.out.println("Vagas ocupadas: " + estacionamento.getVagasOcupadas());
    }
}
