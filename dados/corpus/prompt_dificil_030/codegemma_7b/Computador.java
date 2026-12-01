public class Computador extends EquipamentoEletronico implements Conectavel {

    public Computador(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void ligar() {
        System.out.println("Computador ligado.");
    }

    @Override
    public void desligar() {
        System.out.println("Computador desligado.");
    }

    @Override
    public void conectar() {
        System.out.println("Computador conectado à internet.");
    }

    @Override
    public void desconectar() {
        System.out.println("Computador desconectado da internet.");
    }
}
