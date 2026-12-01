public class Computador extends EquipamentoEletronico implements Conectavel {
    public Computador(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void ligar() {
        System.out.println("Computador " + getMarca() + " " + getModelo() + " ligado.");
    }

    @Override
    public void desligar() {
        System.out.println("Computador " + getMarca() + " " + getModelo() + " desligado.");
    }

    @Override
    public void conectar() {
        System.out.println("Computador " + getMarca() + " " + getModelo() + " conectado à internet.");
    }

    @Override
    public void desconectar() {
        System.out.println("Computador " + getMarca() + " " + getModelo() + " desconectado da internet.");
    }
}
