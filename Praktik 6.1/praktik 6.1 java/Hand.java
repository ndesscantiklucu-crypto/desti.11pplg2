public class Hand {
    Card[] cards = new Card[5];
    int cardCount = 0;

    public void addCard(Card c) {
        if (cardCount < 5 && c != null) {
            cards[cardCount] = c;
            cardCount++;
        }
    }

    public int getTotalPoints() {
        int total = 0;
        int aceCount = 0;

        for (int i = 0; i < cardCount; i++) {
            total += cards[i].points;
            if (cards[i].name.equals("Ace")) {
                aceCount++;
            }
        }

        // Jika poin > 21 dan memiliki Ace, kurangi nilai Ace dari 11 menjadi 1 (-10 poin)
        while (total > 21 && aceCount > 0) {
            total -= 10;
            aceCount--;
        }

        return total;
    }

    public void showHand() {
        for (int i = 0; i < cardCount; i++) {
            System.out.println("  - " + cards[i]);
        }
        System.out.println("  Total Poin: " + getTotalPoints());
    }
}