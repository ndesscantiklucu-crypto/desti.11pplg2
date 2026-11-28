import java.util.Arrays;
import java.util.Scanner;

public class AnagramChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Meminta input string pertama dan kedua dari pengguna
        System.out.print("Masukkan kata/frasa pertama: ");
        String str1 = scanner.nextLine();

        System.out.print("Masukkan kata/frasa kedua: ");
        String str2 = scanner.nextLine();

        // Memproses kedua string
        boolean hasil = cekAnagram(str1, str2);

        // Menampilkan hasil
        System.out.println("\n----------------------------------------");
        if (hasil) {
            System.out.println("Hasil: Kedua kata/frasa tersebut adalah ANAGRAM.");
        } else {
            System.out.println("Hasil: Kedua kata/frasa tersebut BUKAN anagram.");
        }
        System.out.println("----------------------------------------");

        scanner.close();
    }

    // Fungsi untuk memeriksa anagram
    public static boolean cekAnagram(String s1, String s2) {
        // 1. Ubah ke huruf kecil dan hapus semua karakter selain huruf a-z
        String bersih1 = s1.toLowerCase().replaceAll("[^a-z]", "");
        String bersih2 = s2.toLowerCase().replaceAll("[^a-z]", "");

        // Jika panjang setelah dibersihkan berbeda, jelas bukan anagram
        if (bersih1.length() != bersih2.length()) {
            return false;
        }

        // 2. Ubah string menjadi array karakter
        char[] charArray1 = bersih1.toCharArray();
        char[] charArray2 = bersih2.toCharArray();

        // 3. Urutkan array karakter
        Arrays.sort(charArray1);
        Arrays.sort(charArray2);

        // 4. Bandingkan apakah array karakter yang diurutkan sama persis
        return Arrays.equals(charArray1, charArray2);
    }
}