public class ContohException {
    public static void main(String[] args) {

        try {
            int angka1 = 10;
            int angka2 = 0;

            int hasil = angka1 / angka2;

            System.out.println("Hasil: " + hasil);

        } catch (ArithmeticException e) {
            System.out.println("Error: Tidak bisa membagi dengan nol!");
        }
    }
}