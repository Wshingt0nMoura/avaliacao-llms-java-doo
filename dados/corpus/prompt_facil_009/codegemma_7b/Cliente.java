public class Cliente {

    private String nome;
    private String cpf;
    private String email;

    public Cliente(String nome, String cpf, String email) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
    }

    public void atualizarEmail(String novoEmail) {
        if (novoEmail != null && !novoEmail.isEmpty()) {
            this.email = novoEmail;
        } else {
            throw new IllegalArgumentException("O e-mail não pode ser vazio.");
        }
    }

    public void apresentarDados() {
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("E-mail: " + email);
    }
}
