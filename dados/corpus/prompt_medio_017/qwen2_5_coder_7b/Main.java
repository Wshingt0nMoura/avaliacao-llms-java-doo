import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        SistemaReservas sistema = new SistemaReservas();
        Quarto quarto1 = new Quarto(101, "Duplo");
        Quarto quarto2 = new Quarto(102, "Suite");
        Hospede hospede1 = new Hospede("João Silva", "123.456.789-00");
        Hospede hospede2 = new Hospede("Maria Oliveira", "987.654.321-00");

        sistema.adicionarQuarto(quarto1);
        sistema.adicionarQuarto(quarto2);

        try {
            sistema.realizarReserva(quarto1, hospede1, LocalDate.now(), LocalDate.now().plusDays(3));
            System.out.println("Reserva realizada com sucesso.");
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        try {
            sistema.realizarReserva(quarto1, hospede2, LocalDate.now(), LocalDate.now().plusDays(3));
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        try {
            sistema.cancelarReserva(1);
            System.out.println("Reserva cancelada com sucesso.");
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
