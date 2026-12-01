public abstract class EquipamentoEletronico {

    private String marca;
    private String modelo;

    public EquipamentoEletronico(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public abstract void ligar();

    public abstract void desligar();
}
