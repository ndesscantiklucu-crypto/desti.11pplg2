public class Guitar extends StringInstrument {
    private String guitarType;

    public Guitar(String name, double price, boolean onSale, int numStrings, String guitarType) {
        super(name, price, onSale, numStrings);
        this.guitarType = guitarType;
    }

    public String getGuitarType() {
        return guitarType;
    }

    public void setGuitarType(String guitarType) {
        this.guitarType = guitarType;
    }
}