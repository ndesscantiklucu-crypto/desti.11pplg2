public class Shape {
    private int numSides;
    private boolean regular;

    // Constructor pertama (default)
    public Shape() {
        this.numSides = 0;
        this.regular = false;
    }

    // Constructor kedua dengan parameter
    public Shape(int numSides, boolean regular) {
        this.numSides = numSides;
        this.regular = regular;
    }

    // Getter untuk numSides
    public int getNumSides() {
        return numSides;
    }

    // Setter untuk numSides
    public void setNumSides(int numSides) {
        this.numSides = numSides;
    }

    // Getter untuk regular
    public boolean isRegular() {
        return regular;
    }

    // Setter untuk regular
    public void setRegular(boolean regular) {
        this.regular = regular;
    } // <-- Ditambah penutup kurung kurawal di sini

    // Method main untuk menjalankan program
    public static void main(String[] args) {
        Shape bentuk = new Shape(4, true);
        System.out.println("Jumlah sisi: " + bentuk.getNumSides()); // <-- Diperbaiki (tanpa .Type.)
    }
}