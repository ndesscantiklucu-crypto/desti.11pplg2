public class ContohError {
    public static void main(String[] args) {

        // A. Syntax Error
        int angka = 10;
        System.out.println(angka);

        // B. Logic Error
        int panjang = 10;
        int lebar = 5;
        int luas = panjang + lebar;

        System.out.println("Luas: " + luas);

        // C. Exception
        int a = 10;
        int b = 0;
        int hasil = a / b;

        System.out.println("Hasil: " + hasil);
    }
}