import java.util.ArrayList;
import java.util.List;

public class Catalogo {
    private List<Midia> midias;

    public Catalogo() {
        this.midias = new ArrayList<>();
    }

    public void cadastrarMidia(Midia midia) {
        this.midias.add(midia);
    }

    public List<Midia> listarMidias() {
        return this.midias;
    }
}
