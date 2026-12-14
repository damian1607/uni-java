class ConversionStrategyTest {

    public static void main(String[] args) {
        // Celsius to Fahrenheit
        ConversionStrategy celsiusToFahrenheit = new CelsiusToFahrenheitStrategy();
        test(32, celsiusToFahrenheit.convert(0));               // freezing point
        test(-40, celsiusToFahrenheit.convert(-40));            // both scales meet at -40

        // Fahrenheit to Celsius
        ConversionStrategy fahrenheitToCelsius = new FahrenheitToCelsiusStrategy();
        test(0, fahrenheitToCelsius.convert(32));               // freezing point
        test(100, fahrenheitToCelsius.convert(212));            // boiling point

        // Kilometer to mile
        ConversionStrategy kilometerToMile = new KilometerToMileStrategy();
        test(1, kilometerToMile.convert(1.609344));             // exactly one mile
        test(0, kilometerToMile.convert(0));                    // zero stays zero

        // Mile to kilometer
        ConversionStrategy mileToKilometer = new MileToKilometerStrategy();
        test(1.609344, mileToKilometer.convert(1));             // exactly one mile
        test(0, mileToKilometer.convert(0));                    // zero stays zero
    }

    private static void test(double expected, double actual) {
        if (Math.abs(expected - actual) < 0.000001d) {
            System.out.printf("[OK] Expected: %f - Actual: %f\n", expected, actual);
        } else {
            System.out.printf("[ERR] Expected: %f - Actual: %f\n", expected, actual);
        }
    }
}
