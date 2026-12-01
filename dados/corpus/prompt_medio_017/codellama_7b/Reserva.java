package br.com.reservas;

import java.time.LocalDate;

public class Reserva {
    private Hospede hospede;
    private Quarto quarto;
    private LocalDate dataEntrada;
    private LocalDate dataSaida;

    public Reserva(Hospede hospede, Quarto quarto, LocalDate dataEntrada, LocalDate dataSaida) {
        this.hospede = hospede;
        this.quarto = quarto;
        this.dataEntrada = dataEntrada;
        this.dataSaida = dataSaida;
    }

    public Hospede getHospede() {
        return hospede;
    }

    public void setHospede(Hospede hospede) {
        this.hospede = hospede;
    }

    public Quarto getQuarto() {
        return quarto;
    }

    public void setQuarto(Quarto quarto) {
        this.quarto = quarto;
    }

    public LocalDate getDataEntrada() {
        return dataEntrada;
    }

    public void setDataEntrada(LocalDate dataEntrada) {
        this.dataEntrada = dataEntrada;
    }

    public LocalDate getDataSaida() {
        return dataSaida;
    }

    public void setDataSaida(LocalDate dataSaida) {
        this.dataSaida = dataSaida;
    }

    public void realizarReserva() {
        if (quarto.isDisponivel()) {
            quarto.setDisponivel(false);
            hospede.adicionarReserva(this);
        } else {
            throw new RuntimeException("Quarto indisponível");
        }
    }

    public void cancelarReserva() {
        if (quarto.isDisponivel()) {
            quarto.setDisponivel(true);
            hospede.removerReserva(this);
        } else {
            throw new RuntimeException("Quarto indisponível");
        }
    }
}
