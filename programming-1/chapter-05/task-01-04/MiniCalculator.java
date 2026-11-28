import java.util.Scanner;

class MiniCalculator {

    public static void main(String[] args) {
        MiniCalculator miniCalc = new MiniCalculator();
        Scanner input = new Scanner(System.in);

        System.out.print("Please enter the first number: ");
        double firstNumber = input.nextDouble();

        System.out.print("Please enter the second number: ");
        double secondNumber = input.nextDouble();

        System.out.print("Please enter the operator(+, /): ");
        String operator = input.next();

        if (operator.equals("+")) {
            double result = miniCalc.add(firstNumber, secondNumber);
            System.out.println("Result: " + result);
        } else if (operator.equals("/")) {
            if (secondNumber == 0) {
                System.out.println("Division by zero is not possible.");
            } else {
                double result = miniCalc.divide(firstNumber, secondNumber);
                System.out.println("Result: " + result);
            }
        } else {
            System.out.println("Invalid operator.");
        }

        input.close();
    }

    public double add(double x, double y) {
        return x + y;
    }
    
    public double divide(double x, double y) {
        return x / y;
    }
}
