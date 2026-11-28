
public class RumusMath {
    public static void main(String[] args) {

        double x = 3;
        double y = 2;
        double z = 5;

        // a
        double a = Math.sqrt(Math.pow(x, 5) - 6) / 4;

        // b
        double b = Math.pow(x, y) - Math.pow(6, x);

        // c
        double c = 4 * Math.cos(z / 5) - Math.sin(Math.pow(x, 2));

        // d
        double d = Math.pow(x, 4) - Math.sqrt(6 * x - Math.pow(y, 3));

        // e
        double e = 1.0 / (y - 1.0 / (x - Math.pow(2, y)));

        // f
        double f = 7 * Math.cos(Math.sqrt(5 - Math.sin(Math.sqrt(3 * x - 4))));

        System.out.println("Hasil a = " + a);
        System.out.println("Hasil b = " + b);
        System.out.println("Hasil c = " + c);
        System.out.println("Hasil d = " + d);
        System.out.println("Hasil e = " + e);
        System.out.println("Hasil f = " + f);
    }
}
