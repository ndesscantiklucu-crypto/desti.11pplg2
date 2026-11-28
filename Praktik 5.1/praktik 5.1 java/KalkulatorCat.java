import java.util.Scanner;

public class KalkulatorCat {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Meminta input dimensi ruangan
        System.out.print("Masukkan tinggi ruangan (kaki): ");
        double tinggi = scanner.nextDouble();

        System.out.print("Masukkan panjang ruangan (kaki): ");
        double panjang = scanner.nextDouble();

        System.out.print("Masukkan lebar ruangan (kaki): ");
        double lebar = scanner.nextDouble();

        // Menghitung luas permukaan yang akan dicat
        // Luas 4 dinding = 2 * (panjang * tinggi) + 2 * (lebar * tinggi)
        double luasDinding = 2 * (panjang * tinggi) + 2 * (lebar * tinggi);
        
        // Luas langit-langit = panjang * lebar (lantai tidak dicat)
        double luasLangitLangit = panjang * lebar;

        // Total luas area yang harus dicat (dalam kaki persegi / sq ft)
        double totalLuas = luasDinding + luasLangitLangit;

        System.out.println("\n--- HASIL PERHITUNGAN ---");
        System.out.println("Total area yang akan dicat: " + totalLuas + " kaki persegi.");

        // Menghitung jumlah cat yang dibutuhkan (dalam sq ft)
        // Ember 5 liter = 1500 sq ft
        // Ember 1 liter = 300 sq ft
        
        double sisaLuas = totalLuas;

        // Menghitung jumlah ember 5 liter optimal
        int ember5L = (int) (sisaLuas / 1500);
        sisaLuas = sisaLuas % 1500;

        // Menghitung jumlah ember 1 liter optimal (pembulatan ke atas jika ada sisa)
        int ember1L = (int) Math.ceil(sisaLuas / 300);

        // Kasus khusus: jika membeli beberapa ember 1 liter ternyata melebihi/menyamai harga ember 5 liter
        // (Opsional, tapi untuk efisiensi harga: 1 ember 5L = $15, sedangkan 5 ember 1L = $20. 
        // Jika sisa membutuhkan 5 ember 1L, lebih baik dibulatkan menjadi 1 ember 5L tambahan).
        if (ember1L >= 5) {
            ember5L += 1;
            ember1L = 0;
        }

        // Menghitung total biaya
        int totalBiaya = (ember5L * 15) + (ember1L * 4);

        // Menampilkan rekomendasi pembelian
        System.out.println("Jumlah kaleng optimal yang harus dibeli:");
        System.out.println("- Ember 5 liter ($15): " + ember5L + " buah");
        System.out.println("- Ember 1 liter ($4): " + ember1L + " buah");
        System.out.println("Total biaya yang harus dikeluarkan: $" + totalBiaya);

        scanner.close();
    }
}