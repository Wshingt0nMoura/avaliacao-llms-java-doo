public class Smartphone extends EquipamentoEletronico implements Conectavel {

    public Smartphone(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void ligar() {
        System.out.println("Smartphone ligado.");
    }

    @Override
    public void desligar() {
        System.out.println("Smartphone desligado.");
    }

    @Override
    public void conectar() {
        System.out.println("Smartphone conectado à internet.");
    }

    @Override
    public void desconectar() {
        System.out.println("Smartphone desconectado da internet.");
    }
}
