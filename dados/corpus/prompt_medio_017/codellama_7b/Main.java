package br.com.reservas;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Hospede hospede = new Hospede("José", "12345678901", LocalDate.of(1990, 1, 1));
        Quarto quarto = new Quarto(101, "Suite", true);
        Reserva reserva = new Reserva(hospede, quarto, LocalDate.of(2022, 1, 1), LocalDate.of(2022, 1, 3));

        reserva.realizarReserva();

        System.out.println("Hospede: " + hospede.getNome());
        System.out.println("Quarto: " + quarto.getNumero());
        System.out.println("Data de entrada: " + reserva.getDataEntrada());
        System.out.println("Data de saída: " + reserva.getDataSaida());

        reserva.cancelarReserva();

        System.out.println("Hospede: " + hospede.getNome());
        System.out.println("Quarto: " + quarto.getNumero());
        System.out.println("Data de entrada: " + reserva.getDataEntrada());
        System.out.println("Data de saída: " + reserva.getDataSaida());
    }
}
