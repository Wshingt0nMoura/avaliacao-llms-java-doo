public class Main {
    public static void main(String[] args) {
        Estacionamento estacionamento = new Estacionamento(10);

        try {
            estacionamento.registrarEntrada(new Veiculo("ABC123", "Ford Ka"));
            estacionamento.registrarEntrada(new Veiculo("DEF456", "Chevrolet Onix"));
            System.out.println("Vagas ocupadas: " + estacionamento.getQuantidadeVagasOcupadas());

            estacionamento.registrarSaida("ABC123");
            System.out.println("Vagas ocupadas após saída: " + estacionamento.getQuantidadeVagasOcupadas());
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
