public class FactorialCalculator {
    public int num = 10;

    public int getFactorial() {
        int factorial = 1;
        for (int i = 1; i <= num; i++) {
            factorial *= i;
        }
        return factorial;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Factorial: " + num + "! = ");
        for (int i = 1; i <= num; i++) {
            sb.append(i);
            if (i < num) {
                sb.append("*");
            }
        }
        sb.append(" = ").append(getFactorial());
        return sb.toString();
    }

    public static void main(String[] args) {
        FactorialCalculator fc = new FactorialCalculator();
        System.out.println(fc.toString());
    }
}