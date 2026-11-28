public class Instrument {
    private String name;
    private double price;
    private boolean onSale;

    public Instrument(String name, double price, boolean onSale) {
        this.name = name;
        this.price = price;
        this.onSale = onSale;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        if (onSale) {
            return price * 0.85; // 15% lebih murah jika onSale
        }
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isOnSale() {
        return onSale;
    }

    public void setOnSale(boolean onSale) {
        this.onSale = onSale;
    }

    public double getEmployeePrice() {
        return price * 0.75; // Diskon karyawan 25% dari harga awal (75% dari harga awal)
    }
}