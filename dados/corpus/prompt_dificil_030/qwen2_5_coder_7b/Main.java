public class Main {
    public static void main(String[] args) {
        EquipamentoEletronico[] equipamentos = new EquipamentoEletronico[2];
        equipamentos[0] = new Computador("Dell", "Inspiron");
        equipamentos[1] = new Smartphone("Apple", "iPhone 13");

        for (EquipamentoEletronico equipamento : equipamentos) {
            equipamento.ligar();
            equipamento.conectar();
            equipamento.desconectar();
            equipamento.desligar();
            System.out.println();
        }
    }
}
