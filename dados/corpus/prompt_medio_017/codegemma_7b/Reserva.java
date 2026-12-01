class Reserva {
    private Hospede hóspede;
    private Quarto quarto;
    private String dataEntrada;
    private String dataSaída;

    public Reserva(Hospede hóspede, Quarto quarto, String dataEntrada, String dataSaída) {
        this.hóspede = hóspede;
        this.quarto = quarto;
        this.dataEntrada = dataEntrada;
        this.dataSaída = dataSaída;
    }

    public Hospede getHóspede() {
        return hóspede;
    }

    public Quarto getQuarto() {
        return quarto;
    }

    public String getDataEntrada() {
        return dataEntrada;
    }

    public String getDataSaída() {
        return dataSaída;
    }
}
