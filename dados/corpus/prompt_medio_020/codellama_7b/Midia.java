public class Midia {
    private String titulo;
    private int anoLancamento;

    public Midia(String titulo, int anoLancamento) {
        this.titulo = titulo;
        this.anoLancamento = anoLancamento;
    }

    public String getTitulo() {
        return this.titulo;
    }

    public int getAnoLancamento() {
        return this.anoLancamento;
    }
}
