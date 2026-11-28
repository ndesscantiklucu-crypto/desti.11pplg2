public class OperasiMatriks {
    public static void main(String[] args) {
        // Soal pendahuluan 1: Array 1D bertipe int bernama score berukuran 9
        int[] score = new int[9];

        // Soal pendahuluan 2: Array 2D bertipe float bernama price (10 baris, 3 kolom)
        float[][] price = new float[10][3];

        // Nomor 1: Array 2D matrix bertipe long (4 baris, 3 kolom) semua bernilai 5
        long[][] matrix = new long[4][3];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 3; j++) {
                matrix[i][j] = 5L;
            }
        }

        // Nomor 2: Array 1D values bertipe byte berukuran 10 semua bernilai 1
        byte[] values = new byte[10];
        for (int i = 0; i < 10; i++) {
            values[i] = 1;
        }

        System.out.println("Semua array berhasil dideklarasikan dan diinisialisasi.");
    }
}