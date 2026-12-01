package br.com.reservas;

public class Quarto {
    private int numero;
    private String categoria;
    private boolean disponivel;

    public Quarto(int numero, String categoria, boolean disponivel) {
        this.numero = numero;
        this.categoria = categoria;
        this.disponivel = disponivel;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
}
