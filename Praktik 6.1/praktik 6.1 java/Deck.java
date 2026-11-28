import java.util.Random;

public class Deck {
    Card[] cardArray = new Card[52];
    private int currentCard = 0;

    Deck() {
        int suits = 4;
        int cardType = 13;
        int cardCount = 0;
        for (int i = 1; i <= suits; i++) {
            for (int j = 1; j <= cardType; j++) {
                cardArray[cardCount] = new Card(i, j);
                cardCount++;
            }
        }
    }

    public void shuffle() {
        Random rand = new Random();
        for (int i = 0; i < cardArray.length; i++) {
            int randomIndex = rand.nextInt(cardArray.length);
            Card temp = cardArray[i];
            cardArray[i] = cardArray[randomIndex];
            cardArray[randomIndex] = temp;
        }
        currentCard = 0;
    }

    public Card dealCard() {
        if (currentCard < cardArray.length) {
            return cardArray[currentCard++];
        }
        return null;
    }

    public void print() {
        for (int i = 0; i < cardArray.length; i++) {
            System.out.println(cardArray[i]);
        }
    }
}