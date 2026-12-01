public class Main {

    public static void main(String[] args) {
        Computador computador = new Computador("Dell", "Inspiron");
        Smartphone smartphone = new Smartphone("Samsung", "Galaxy S23");

        computador.ligar();
        smartphone.ligar();

        computador.desligar();
        smartphone.desligar();

        computador.conectar();
        smartphone.conectar();

        computador.desconectar();
        smartphone.desconectar();
    }
}
