// Classe Smartphone
class Smartphone extends EquipamentoEletronico implements Conectavel {
    private String conexao;

    public Smartphone(String marca, String modelo, String conexao) {
        super(marca, modelo);
        this.conexao = conexao;
    }

    @Override
    public void ligar() {
        System.out.println("Ligando smartphone...");
    }

    @Override
    public void desligar() {
        System.out.println("Desligando smartphone...");
    }

    @Override
    public void conectar() {
        System.out.println("Conectando smartphone à internet...");
    }

    @Override
    public void desconectar() {
        System.out.println("Desconectando smartphone da internet...");
    }
}
