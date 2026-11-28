public class MainStudent {
    public static void main(String[] args) {
        // Nomor 5: Membuat tiga instance dari class Student berdasarkan tabel
        Student mary = new Student("Mary Jones", 14, 46);
        Student john = new Student("John Stiner", 60, 173);
        Student ari = new Student("Ari Samala", 31, 69);

        // Nomor 6: Menambahkan 13 kredit dan 52 poin mutu ke mahasiswa "Ari Samala"
        ari.tambahNilaiSemester(13, 52);

        // Cek hasil akhir Ari Samala
        System.out.println("=== Data Setelah Update (Ari Samala) ===");
        ari.tampilkanInfo();
    }
}