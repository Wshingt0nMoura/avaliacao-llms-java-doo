public class Main {
    public static void main(String[] args) {
        Veiculo meuCarro = new Veiculo("Toyota", "Corolla", 2020);

        System.out.println("Veículo: " + meuCarro.getMarca() + " " + meuCarro.getModelo() + " " + meuCarro.getAno());
        System.out.println("Velocidade atual: " + meuCarro.getVelocidadeAtual());

        meuCarro.acelerar(20);
        System.out.println("Acelerando 20 km/h: " + meuCarro.getVelocidadeAtual());

        meuCarro.frear(10);
        System.out.println("Freando 10 km/h: " + meuCarro.getVelocidadeAtual());

        meuCarro.frear(30);
        System.out.println("Freando 30 km/h: " + meuCarro.getVelocidadeAtual());
    }
}
