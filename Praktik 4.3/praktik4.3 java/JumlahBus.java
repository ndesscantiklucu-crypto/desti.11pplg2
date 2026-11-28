
import java.util.Scanner;

public class JumlahBus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int kapasitasBus = 45;

        System.out.print("Masukkan jumlah orang yang mendaftar: ");
        int orang = input.nextInt();

        int jumlahBus = orang / kapasitasBus;
        int naikVan = orang % kapasitasBus;

        System.out.println("Jumlah bus yang diperlukan: " + jumlahBus);
        System.out.println("Jumlah orang yang naik van: " + naikVan);

        input.close();
    }
}
