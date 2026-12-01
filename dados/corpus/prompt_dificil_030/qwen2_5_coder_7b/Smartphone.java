public class Smartphone extends EquipamentoEletronico implements Conectavel {
    public Smartphone(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void ligar() {
        System.out.println("Smartphone " + getMarca() + " " + getModelo() + " ligado.");
    }

    @Override
    public void desligar() {
        System.out.println("Smartphone " + getMarca() + " " + getModelo() + " desligado.");
    }

    @Override
    public void conectar() {
        System.out.println("Smartphone " + getMarca() + " " + getModelo() + " conectado à internet.");
    }

    @Override
    public void desconectar() {
        System.out.println("Smartphone " + getMarca() + " " + getModelo() + " desconectado da internet.");
    }
}
