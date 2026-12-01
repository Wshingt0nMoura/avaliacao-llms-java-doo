public class Catalogo {

    private List<Midia> midias;

    public Catalogo() {
        this.midias = new ArrayList<>();
    }

    public void cadastrarMidia(Midia media) {
        midias.add(media);
    }

    public List<Midia> listarMidias() {
        return midias;
    }
}
