public class Main {
    public static void main(String[] args) {
        List<Animal> animais = new ArrayList<>();
        animais.add(new Cachorro("Rex", 3));
        animais.add(new Gato("Whiskers", 2));
        animais.add(new Vaca("Molly", 5));

        for (Animal animal : animais) {
            animal.emitirSom();
        }
    }
}
