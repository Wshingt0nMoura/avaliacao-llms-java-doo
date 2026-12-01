// Método main
public class Main {
    public static void main(String[] args) {
        EquipamentoEletronico computador = new Computador("Dell", "Inspiron", "Wi-Fi");
        computador.ligar();
        computador.conectar();
        computador.desconectar();
        computador.desligar();

        EquipamentoEletronico smartphone = new Smartphone("Samsung", "Galaxy S21", "4G");
        smartphone.ligar();
        smartphone.conectar();
        smartphone.desconectar();
        smartphone.desligar();
    }
}
