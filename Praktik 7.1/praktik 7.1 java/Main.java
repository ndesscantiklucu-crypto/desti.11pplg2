import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Membuat dua kartu acak pertama (seperti soal nomor 7)
        int suitNumber1 = (int)(Math.random() * 4.0 + 1);
        int faceNumber1 = (int)(Math.random() * 13.0 + 1);
        Card card1 = new Card(suitNumber1, faceNumber1);

        int suitNumber2 = (int)(Math.random() * 4.0 + 1);
        int faceNumber2 = (int)(Math.random() * 13.0 + 1);
        Card card2 = new Card(suitNumber2, faceNumber2);

        System.out.println("Kartu 1: " + card1);
        System.out.println("Kartu 2: " + card2);

        // a. Tampilkan total nilai poin untuk dua kartu acak tersebut
        int totalPoints = card1.getPoints() + card2.getPoints();
        System.out.println("-> Total poin untuk 2 kartu awal: " + totalPoints);
        
        int cardCount = 2;

        // c. Buat loop untuk menambah kartu hingga poin > 21, pengguna berhenti, atau kartu mencapai 5
        while (cardCount < 5 && totalPoints <= 21) {
            // b. Tanyakan kepada pengguna apakah mereka ingin kartu lagi
            System.out.print("\nApakah Anda ingin kartu lagi? (y/n): ");
            String choice = scanner.nextLine().trim();

            if (choice.equalsIgnoreCase("y")) {
                int suitNum = (int)(Math.random() * 4.0 + 1);
                int faceNum = (int)(Math.random() * 13.0 + 1);
                Card newCard = new Card(suitNum, faceNum);
                cardCount++;
                totalPoints += newCard.getPoints();

                // Tampilkan kartu baru dan poin untuk semua kartu di tangan (Hand)
                System.out.println("Kartu baru ditambahkan: " + newCard);
                System.out.println("-> Total kartu di Hand: " + cardCount);
                System.out.println("-> Total poin saat ini: " + totalPoints);

                // Cek kondisi batas poin
                if (totalPoints > 21) {
                    System.out.println("Poin Anda melebihi 21! Anda kalah.");
                    break;
                }
                
                // Cek kondisi batas maksimal kartu
                if (cardCount == 5) {
                    System.out.println("Jumlah kartu telah mencapai batas maksimal (5 kartu).");
                    break;
                }
            } else {
                System.out.println("Anda memutuskan untuk tidak menambah kartu.");
                break;
            }
        }

        System.out.println("Permainan selesai. Total poin akhir Anda: " + totalPoints);
        scanner.close();
    }
}