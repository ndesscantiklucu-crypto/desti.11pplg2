
public class GabungString {
    public static void main(String[] args) {

        // Deklarasi dan instansiasi dua object String
        String s1 = new String("Selamat ");
        String s2 = new String("Datang");

        // Menggabungkan kedua String ke object ketiga
        String s3 = s1 + s2;

        // Menampilkan hasil
        System.out.println("String pertama  : " + s1);
        System.out.println("String kedua    : " + s2);
        System.out.println("Hasil gabungan  : " + s3);
    }
}
