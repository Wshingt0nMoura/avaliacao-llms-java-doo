import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Catalogo catalogo = new Catalogo();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1. Cadastrar Filme");
            System.out.println("2. Cadastrar Música");
            System.out.println("3. Listar Mídias");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Título do Filme: ");
                    String tituloFilme = scanner.nextLine();
                    System.out.print("Ano de Lançamento: ");
                    int anoFilme = scanner.nextInt();
                    System.out.print("Duração (minutos): ");
                    int duracaoFilme = scanner.nextInt();
                    scanner.nextLine(); // Limpar buffer
                    catalogo.cadastrarMidia(new Filme(tituloFilme, anoFilme, duracaoFilme));
                    break;
                case 2:
                    System.out.print("Título da Música: ");
                    String tituloMusica = scanner.nextLine();
                    System.out.print("Ano de Lançamento: ");
                    int anoMusica = scanner.nextInt();
                    System.out.print("Artista: ");
                    String artistaMusica = scanner.nextLine();
                    System.out.print("Duração (minutos): ");
                    int duracaoMusica = scanner.nextInt();
                    scanner.nextLine(); // Limpar buffer
                    catalogo.cadastrarMidia(new Musica(tituloMusica, anoMusica, artistaMusica, duracaoMusica));
                    break;
                case 3:
                    catalogo.listarMidias();
                    break;
                case 4:
                    System.out.println("Saindo...");
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}
