public class TestMusicStore {
    public static void main(String[] args) {
        Guitar myGuitar = new Guitar("Fender Stratocaster", 2000.0, true, 6, "Electric");

        System.out.println("Nama Alat Musik: " + myGuitar.getName());
        System.out.println("Jenis Gitar: " + myGuitar.getGuitarType());
        System.out.println("Jumlah Senar: " + myGuitar.getNumStrings());
        System.out.println("Status On Sale: " + myGuitar.isOnSale());
        System.out.println("Harga Final (dengan diskon onSale): $" + myGuitar.getPrice());
        System.out.println("Harga Khusus Karyawan (diskon 25%): $" + myGuitar.getEmployeePrice());
    }
}