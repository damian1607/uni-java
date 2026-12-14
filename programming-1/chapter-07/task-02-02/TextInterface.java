import java.util.Scanner;

class TextInterface {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Available conversions:");
        System.out.println("1: Celsius -> Fahrenheit");
        System.out.println("2: Fahrenheit -> Celsius");
        System.out.println("3: Kilometer -> Mile");
        System.out.println("4: Mile -> Kilometer");
        System.out.print("Please choose a conversion: ");
        int choice = input.nextInt();

        ConversionStrategy strategy = selectStrategy(choice);
        if (strategy == null) {
            System.out.println("Invalid conversion.");
        } else {
            System.out.print("Please enter the value: ");
            double value = input.nextDouble();

            double result = strategy.convert(value);    // the chosen subclass decides how to convert
            System.out.println("Result: " + result);
        }

        input.close();
    }

    public static ConversionStrategy selectStrategy(int choice) {
        if (choice == 1) {
            return new CelsiusToFahrenheitStrategy();
        } else if (choice == 2) {
            return new FahrenheitToCelsiusStrategy();
        } else if (choice == 3) {
            return new KilometerToMileStrategy();
        } else if (choice == 4) {
            return new MileToKilometerStrategy();
        } else {
            return null;
        }
    }
}
