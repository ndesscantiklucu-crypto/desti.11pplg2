import java.util.Scanner;

public class BeratPlanet {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Meminta input berat pengguna di Bumi
        System.out.print("Masukkan berat badan Anda di Bumi (lbs): ");
        double beratBumi = scanner.nextDouble();

        // Menampilkan menu pilihan planet
        System.out.println("\nPilih planet tujuan:");
        System.out.println("1. Merkurius");
        System.out.println("2. Venus");
        System.out.println("3. Mars");
        System.out.println("4. Jupiter");
        System.out.println("5. Saturnus");
        System.out.println("6. Uranus");
        System.out.println("7. Neptunus");
        System.out.print("Masukkan pilihan nomor planet (1-7): ");
        int pilihan = scanner.nextInt();

        double beratTujuan = 0;
        String namaPlanet = "";

        // Menggunakan logika switch untuk menghitung berat berdasarkan pilihan
        switch (pilihan) {
            case 1:
                namaPlanet = "Merkurius";
                beratTujuan = beratBumi * 0.38;
                break;
            case 2:
                namaPlanet = "Venus";
                beratTujuan = beratBumi * 0.91;
                break;
            case 3:
                namaPlanet = "Mars";
                beratTujuan = beratBumi * 0.38;
                break;
            case 4:
                namaPlanet = "Jupiter";
                beratTujuan = beratBumi * 2.36;
                break;
            case 5:
                namaPlanet = "Saturnus";
                beratTujuan = beratBumi * 0.92;
                break;
            case 6:
                namaPlanet = "Uranus";
                beratTujuan = beratBumi * 0.89;
                break;
            case 7:
                namaPlanet = "Neptunus";
                beratTujuan = beratBumi * 1.13;
                break;
            default:
                System.out.println("Pilihan tidak valid!");
                scanner.close();
                return;
        }

        // Menampilkan hasil sesuai format yang diminta soal
        System.out.println("\nYour weight on " + namaPlanet + " is " + beratTujuan + " lbs.");

        scanner.close();
    }
}