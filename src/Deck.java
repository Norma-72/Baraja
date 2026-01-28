import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Deck {

    private ArrayList<Card> cartas = new ArrayList<>();

    public Deck() {
        String[] palos = {"Treboles", "Corazones", "Picas", "Diamantes"};
        String[] valores = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "A", "J", "Q", "K"};

        for (String p : palos) {
            String c = (p.equals("Corazones") || p.equals("Diamantes")) ? "Rojo" : "Negro";

            for (String v : valores) {
                cartas.add(new Card(p, c, v));
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(cartas);
        System.out.println("Se mezcló el deck");
    }
    public void head() {
        Card carta = cartas.remove(0);
        System.out.println(carta);
        System.out.println("Quedan " + cartas.size() + " cartas en deck");
    }

    public void pick() {
        Random r = new Random();
        int indiceAzar = r.nextInt(cartas.size());
        Card carta = cartas.remove(indiceAzar);
        System.out.println(carta);
        System.out.println("Quedan " + cartas.size()+ " cartas en deck");
    }

    public void hand() {
        for (int i = 0; i < 5; i++) {
            System.out.println(cartas.remove(0));
        }
        System.out.println("Quedan " + cartas.size() + " cartas en deck");
    }
}

class Main {
    public static void main(String[] args) {
        Deck miMazo =new Deck();

        miMazo.shuffle();

        System.out.println("\n--- Sacando la primera carta ---");
        miMazo.head();

        System.out.println("\n--- Sacando una al azar ---");
        miMazo.pick();

        System.out.println("\n--- Repartiendo mano de 5 ---");
        miMazo.hand();
    }
}