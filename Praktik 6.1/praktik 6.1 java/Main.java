import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Deck d = new Deck();
        d.shuffle();

        Hand playerHand = new Hand();
        Hand dealerHand = new Hand();

        // Distribusikan 2 kartu awal untuk Pemain dan Dealer
        playerHand.addCard(d.dealCard());
        playerHand.addCard(d.dealCard());

        dealerHand.addCard(d.dealCard());
        dealerHand.addCard(d.dealCard());

        System.out.println("=== Kartu Anda ===");
        playerHand.showHand();

        // Giliran Pemain
        while (playerHand.cardCount < 5 && playerHand.getTotalPoints() <= 21) {
            System.out.print("\nApakah Anda ingin mengambil kartu lagi? (y/n): ");
            char jawab = input.next().toLowerCase().charAt(0);
            if (jawab == 'y') {
                playerHand.addCard(d.dealCard());
                System.out.println("=== Kartu Anda ===");
                playerHand.showHand();
            } else {
                break;
            }
        }

        int playerPoints = playerHand.getTotalPoints();
        if (playerPoints > 21) {
            System.out.println("\nPoin Anda melebihi 21 (Bust)! Dealer menang.");
        } else {
            // Giliran Dealer (berhenti mengambil kartu jika poin >= 16)
            while (dealerHand.cardCount < 5 && dealerHand.getTotalPoints() < 16) {
                dealerHand.addCard(d.dealCard());
            }

            System.out.println("\n=== Kartu Dealer ===");
            dealerHand.showHand();

            int dealerPoints = dealerHand.getTotalPoints();
            System.out.println("\n=== Hasil Akhir ===");
            if (dealerPoints > 21 || playerPoints > dealerPoints) {
                System.out.println("Selamat! Anda menang!");
            } else if (playerPoints < dealerPoints) {
                System.out.println("Dealer menang!");
            } else {
                System.out.println("Permainan Seri (Tie)!");
            }
        }
        input.close();
    }
}