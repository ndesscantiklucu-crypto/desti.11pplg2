import java.util.Scanner;

public class MountvilleAdmission {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Meminta input data dari pengguna
        System.out.print("Apakah mahasiswa merupakan valedictorian atau salutatorian? (ya/tidak): ");
        String statusPeringkat = scanner.next().trim().toLowerCase();

        int jumlahSiswa = 0;
        if (statusPeringkat.equals("ya")) {
            System.out.print("Masukkan jumlah siswa di sekolah tersebut: ");
            jumlahSiswa = scanner.nextInt();
        }

        System.out.print("Masukkan GPA mahasiswa (contoh: 3.5): ");
        double gpa = scanner.nextDouble();

        System.out.print("Masukkan skor SAT mahasiswa (contoh: 1200): ");
        int sat = scanner.nextInt();

        boolean diterima = false;

        // Memeriksa kriteria penerimaan
        // Kriteria 1: Valedictorian / salutatorian dari sekolah dengan >= 1400 siswa
        if (statusPeringkat.equals("ya") && jumlahSiswa >= 1400) {
            diterima = true;
        }
        // Kriteria 2: GPA >= 4.0 dan SAT >= 1100
        else if (gpa >= 4.0 && sat >= 1100) {
            diterima = true;
        }
        // Kriteria 3: GPA >= 3.5 dan SAT >= 1300
        else if (gpa >= 3.5 && sat >= 1300) {
            diterima = true;
        }
        // Kriteria 4: GPA >= 3.0 dan SAT >= 1500
        else if (gpa >= 3.0 && sat >= 1500) {
            diterima = true;
        }

        // Menampilkan hasil keputusan
        System.out.println("\n----------------------------------------");
        if (diterima) {
            System.out.println("Selamat! Mahasiswa DITERIMA di Mountville University.");
        } else {
            System.out.println("Maaf, mahasiswa TIDAK DITERIMA di Mountville University.");
        }
        System.out.println("----------------------------------------");

        scanner.close();
    }
}