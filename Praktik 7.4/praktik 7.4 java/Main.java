import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Student mhs = new Student("Budi", "Santoso", "Wijaya", new Date(), 
                                  "2026001", "Ilmu Komputer", "Sarjana", 2028);

        String[] nilai = {"A", "A-", "B+", "B"};
        mhs.calculateGpa(nilai);

        System.out.println("Nama: " + mhs.getName());
        System.out.println("NIM: " + mhs.getNim());
        System.out.println("Jurusan Awal: " + mhs.getMajor());
        System.out.println("IPK: " + String.format("%.2f", mhs.getGpa()));

        mhs.changeMajor("Matematika");
        System.out.println("Jurusan Baru: " + mhs.getMajor());
    }
}