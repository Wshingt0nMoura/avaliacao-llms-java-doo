class Main {
    public static void main(String[] args) {
        Veiculo veiculo = new Veiculo("Ford", "Mustang", 2022);

        System.out.println("Velocidade atual: " + veiculo.getVelocidadeAtual());

        veiculo.acelerar();
        System.out.println("Velocidade atual: " + veiculo.getVelocidadeAtual());

        veiculo.acelerar();
        System.out.println("Velocidade atual: " + veiculo.getVelocidadeAtual());

        veiculo.frear();
        System.out.println("Velocidade atual: " + veiculo.getVelocidadeAtual());

        veiculo.setVelocidadeAtual(10);
        System.out.println("Velocidade atual: " + veiculo.getVelocidadeAtual());
    }
}
