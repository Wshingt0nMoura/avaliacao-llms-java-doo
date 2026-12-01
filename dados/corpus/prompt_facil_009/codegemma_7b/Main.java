public class Main {

    public static void main(String[] args) {
        Cliente cliente = new Cliente("João", "123.456.789-00", "joao@email.com");
        cliente.atualizarEmail("novo@email.com");
        cliente.apresentarDados();
    }
}
