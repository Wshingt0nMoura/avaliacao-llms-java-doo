import java.util.ArrayList;
import java.util.List;

class Catalogo {
    private List<Midia> midias;

    public Catalogo() {
        this.midias = new ArrayList<>();
    }

    public void cadastrarMidia(Midia midia) {
        midias.add(midia);
    }

    public void listarMidias() {
        for (Midia midia : midias) {
            System.out.println(midia);
        }
    }
}
