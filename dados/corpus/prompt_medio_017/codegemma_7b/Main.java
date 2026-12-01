public class Main {

    public static void main(String[] args) {
        Quarto quarto1 = new Quarto(1, "Standard", true);
        Quarto quarto2 = new Quarto(2, "Deluxe", false);

        Hospede hóspede1 = new Hospede("João", "123.456.789-00");
        Hospede hóspede2 = new Hospede("Maria", "987.654.321-00");

        Reserva reserva1 = new Reserva(hóspede1, quarto1, "2023-10-26", "2023-10-30");
        Reserva reserva2 = new Reserva(hóspede2, quarto2, "2023-11-01", "2023-11-05");

        System.out.println("Reserva 1:");
        System.out.println(reserva1);

        System.out.println("Reserva 2:");
        System.out.println(reserva2);
    }
}
