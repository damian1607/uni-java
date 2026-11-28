import java.util.Arrays;

class Main {

    public static void main(String[] args) {
        int limit = 50;

        search(new int[] {10, 20, 30, 40, 50, 60, 70}, limit);  // finds 60
        search(new int[] {5, 15, 25, 35, 45}, limit);           // finds nothing
        search(new int[] {60, 70, 80, 90}, limit);              // finds 60
        search(new int[] {}, limit);                            // empty array
    }

    public static void search(int[] numbers, int limit) {
        System.out.println("Array: " + Arrays.toString(numbers));
        System.out.println("Limit: " + limit);

        if (numbers.length == 0) {
            System.out.println("Array is empty. No value to check.");
            System.out.println();
            return;
        }

        System.out.println("Checked values:");
        boolean found = false;
        for (int number : numbers) {
            System.out.println(number);
            if (number > limit) {
                System.out.println("Found value: " + number);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No value meets the condition.");
        }
        System.out.println();
    }

}
