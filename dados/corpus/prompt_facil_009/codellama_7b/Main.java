class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("João", "12345678900", "joao@email.com");
        cliente.apresentarDados();

        cliente.atualizarEmail("joao@novoemail.com");
        cliente.apresentarDados();
    }
}
