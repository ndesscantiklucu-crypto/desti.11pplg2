public class Student {
    // Instance variable
    private String nama;
    private int kredit;
    private double gpa; // Indeks Prestasi (IP)
    private double poinMutu;

    // Constructor method
    public Student(String nama, int kredit, double poinMutu) {
        this.nama = nama;
        this.kredit = kredit;
        this.poinMutu = poinMutu;
        
        // Menghitung GPA awal jika kredit tidak 0
        if (kredit > 0) {
            this.gpa = poinMutu / kredit;
        } else {
            this.gpa = 0.0;
        }
    }

    // a. Method untuk mengembalikan nilai rata-rata IP (GPA) saat ini (poin mutu dibagi kredit)
    public double getGPA() {
        if (kredit > 0) {
            return poinMutu / kredit;
        }
        return 0.0;
    }

    // b. Method untuk memperbarui kredit, poin mutu, dan IP berdasarkan input baru
    public void tambahNilaiSemester(int kreditBaru, double poinMutuBaru) {
        this.kredit += kreditBaru;
        this.poinMutu += poinMutuBaru;
        this.gpa = this.poinMutu / this.kredit; // Memperbarui IP
    }

    // Getter tambahan untuk melihat informasi mahasiswa (opsional)
    public void tampilkanInfo() {
        System.out.println("Nama Mahasiswa : " + nama);
        System.out.println("Total Kredit   : " + kredit);
        System.out.println("Total Poin Mutu: " + poinMutu);
        System.out.println("IP (GPA) Saat Ini: " + getGPA());
    }

    // Method main untuk mencoba menjalankan class Student
    public static void main(String[] args) {
        // Membuat objek Student baru (contoh: awal masuk punya 18 kredit dengan poin mutu 64.8)
        Student mahasiswa1 = new Student("Budi", 18, 64.8);
        
        System.out.println("=== Kondisi Awal ===");
        mahasiswa1.tampilkanInfo();

        // Menambahkan data semester baru (misal ambil 20 kredit baru, dapat 72 poin mutu)
        mahasiswa1.tambahNilaiSemester(20, 72.0);

        System.out.println("\n=== Setelah Update Semester Baru ===");
        mahasiswa1.tampilkanInfo();
    }
}