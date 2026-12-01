class Quarto {
    private int número;
    private String categoria;
    private boolean disponível;

    public Quarto(int número, String categoria, boolean disponível) {
        this.número = número;
        this.categoria = categoria;
        this.disponível = disponível;
    }

    public int getNúmero() {
        return número;
    }

    public String getCategoria() {
        return categoria;
    }

    public boolean isDisponível() {
        return disponível;
    }

    public void setDisponível(boolean disponível) {
        this.disponível = disponível;
    }
}
