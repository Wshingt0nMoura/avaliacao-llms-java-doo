public class Main {
    public static void main(String[] args) {
        Estoque estoque = new Estoque("Notebook", 10);

        System.out.println("Quantidade atual: " + estoque.getQuantidadeDisponivel());

        estoque.adicionarUnidades(5);
        System.out.println("Depois de adicionar 5 unidades: " + estoque.getQuantidadeDisponivel());

        estoque.retirarUnidades(3);
        System.out.println("Depois de retirar 3 unidades: " + estoque.getQuantidadeDisponivel());

        try {
            estoque.retirarUnidades(10);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            estoque.retirarUnidades(-2);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            estoque.adicionarUnidades(-3);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
