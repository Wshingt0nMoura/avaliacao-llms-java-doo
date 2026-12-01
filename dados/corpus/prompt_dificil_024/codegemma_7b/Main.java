public class Main {
    public static void main(String[] args) {
        Animal[] animais = new Animal[]{
                new Cachorro("Rex", 3),
                new Gato("Whiskers", 2),
                new Vaca("Daisy", 5)
        };

        for (Animal animal : animais) {
            animal.emitirSom();
        }
    }
}
