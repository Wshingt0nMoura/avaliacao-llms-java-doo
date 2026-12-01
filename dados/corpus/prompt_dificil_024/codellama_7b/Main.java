// Método main
public class Main {
    public static void main(String[] args) {
        List<Animal> animais = new ArrayList<>();
        animais.add(new Cachorro("Boby", 3));
        animais.add(new Gato("Whiskers", 2));
        animais.add(new Vaca("Bella", 4));

        for (Animal animal : animais) {
            animal.emitirSom();
        }
    }
}
