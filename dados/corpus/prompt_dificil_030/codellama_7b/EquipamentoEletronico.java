// Classe abstrata EquipamentoEletronico
abstract class EquipamentoEletronico {
    private String marca;
    private String modelo;

    public EquipamentoEletronico(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public abstract void ligar();

    public abstract void desligar();
}
