import java.util.Scanner;

public class PesanRahasia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String pesanRahasia = "";
        
        System.out.println("Masukkan 10 angka rahasia satu per satu (angka 1 - 7):");

        int count = 0;
        while (count < 10) {
            System.out.print("Masukkan angka ke-" + (count + 1) + ": ");
            int angka = scanner.nextInt();

            String huruf = "";
            boolean valid = true;

            // Menggunakan switch untuk menerjemahkan angka ke huruf
            switch (angka) {
                case 1:
                    huruf = "D";
                    break;
                case 2:
                    huruf = "W";
                    break;
                case 3:
                    huruf = "E";
                    break;
                case 4:
                    huruf = "L";
                    break;
                case 5:
                    huruf = "H";
                    break;
                case 6:
                    huruf = "O";
                    break;
                case 7:
                    huruf = "R";
                    break;
                default:
                    valid = false;
                    System.out.println("Angka belum terpecahkan! Silakan masukkan angka baru (1-7).");
                    break;
            }

            // Jika angka valid (1-7), tambahkan ke pesan dan lanjut ke hitungan berikutnya
            if (valid) {
                pesanRahasia += huruf;
                count++;
            }
        }

        // Menampilkan hasil akhir pesan rahasia yang telah diuraikan
        System.out.println("\nPesan rahasia yang diuraikan: " + pesanRahasia);

        scanner.close();
    }
}