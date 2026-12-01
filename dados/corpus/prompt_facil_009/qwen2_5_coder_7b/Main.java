public class Main {
    public static void main(String[] args) {
        try {
            Cliente cliente = new Cliente("João Silva", "123.456.789-00", "joao.silva@example.com");
            cliente.apresentarDados();
            cliente.atualizarEmail("joao.novoemail@example.com");
            cliente.apresentarDados();
        } catch (IllegalArgumentException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }
}
