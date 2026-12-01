package br.com.reservas;

import java.time.LocalDate;

public class Hospede {
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;
    private boolean reserva;

    public Hospede(String nome, String cpf, LocalDate dataNascimento) {
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public boolean isReserva() {
        return reserva;
    }

    public void setReserva(boolean reserva) {
        this.reserva = reserva;
    }

    public void adicionarReserva(Reserva reserva) {
        this.reserva = true;
    }

    public void removerReserva(Reserva reserva) {
        this.reserva = false;
    }
}
