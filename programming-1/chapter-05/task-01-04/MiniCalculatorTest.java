class MiniCalculatorTest {

    public static void main(String[] args) {
        MiniCalculator miniCalc = new MiniCalculator();

        // Addition
        test(5, miniCalc.add(2,3));             // two positive numbers
        test(4, miniCalc.add(-3,7));         // with a negative number
        test(-10, miniCalc.add(-4, -6));        // two negative numbers
        test(5, miniCalc.add(0, 5));            // zero as first operand
        test(3.75, miniCalc.add(1.5, 2.25));    // decimal numbers
 
        // Division
        test(5, miniCalc.divide(10, 2));        // two positive numbers
        test(3.5, miniCalc.divide(7, 2));       // decimal result
        test(-3, miniCalc.divide(-9, 3));       // with a negative number
        test(4, miniCalc.divide(-8, -2));       // two negative numbers
        test(0, miniCalc.divide(0, 5));         // zero as first operand
    }

    private static void test(double expected, double actual) {
        if (Math.abs(expected - actual) < 0.000001d) {
            System.out.printf("[OK] Expected: %f - Actual: %f\n", expected, actual);
        } else {
            System.out.printf("[ERR] Expected: %f - Actual: %f\n", expected, actual);
        }
    }
}
