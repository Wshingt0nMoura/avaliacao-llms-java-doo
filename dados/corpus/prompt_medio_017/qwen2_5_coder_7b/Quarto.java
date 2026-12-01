class Quarto {
    private int numero;
    private String categoria;
    private boolean disponivel;

    public Quarto(int numero, String categoria) {
        this.numero = numero;
        this.categoria = categoria;
        this.disponivel = true;
    }

    public int getNumero() {
        return numero;
    }

    public String getCategoria() {
        return categoria;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public String toString() {
        return "Quarto " + numero + " (" + categoria + ")";
    }
}
