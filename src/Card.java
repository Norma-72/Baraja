public class Card {
    public String palo;
    public String color;
    public String valor;

    public Card(String palo, String color, String valor) {
        this.palo=palo;
        this.color=color;
        this.valor=valor;
    }

    public String toString() {
        return "{"+palo+"},{"+color+"},{"+valor;
    }
}


