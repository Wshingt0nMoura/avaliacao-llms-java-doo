// Classe Computador
class Computador extends EquipamentoEletronico implements Conectavel {
    private String conexao;

    public Computador(String marca, String modelo, String conexao) {
        super(marca, modelo);
        this.conexao = conexao;
    }

    @Override
    public void ligar() {
        System.out.println("Ligando computador...");
    }

    @Override
    public void desligar() {
        System.out.println("Desligando computador...");
    }

    @Override
    public void conectar() {
        System.out.println("Conectando computador à internet...");
    }

    @Override
    public void desconectar() {
        System.out.println("Desconectando computador da internet...");
    }
}
