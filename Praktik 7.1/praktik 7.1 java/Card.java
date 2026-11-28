public class Card {
    String suit, name;
    int points;

    // Constructor Card
    public Card(int n1, int n2) {
        // Contoh sederhana penentuan poin berdasarkan n2 (nilai kartu)
        this.points = (n2 > 10) ? 10 : n2; // Biasanya kartu King/Queen/Jack bernilai 10
        
        // Pengaturan sederhana untuk nama dan suit (bisa disesuaikan dengan modul praktikummu)
        this.name = String.valueOf(n2);
        this.suit = String.valueOf(n1);
    }

    public int getPoints() {
        return points;
    }

    public String getName() {
        return name;
    }

    public String getSuit() {
        return suit;
    }

    public String toString() {
        return "The " + name + " of " + suit;
    }
}