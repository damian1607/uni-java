class Main {

    public static void main(String[] args) {
        int limit = 50;
        int[] numbers1 = {10, 20, 30, 40, 50, 60, 70};
        int[] numbers2 = {5, 15, 25, 35, 45};
        int[] numbers3 = {60, 70, 80, 90};
        int[] numbers4 = {};

        // Search method with return
        System.out.println(findFirstIndex(numbers1, limit));    // prints 5
        System.out.println(findFirstIndex(numbers2, limit));    // prints -1
        System.out.println(findFirstIndex(numbers3, limit));    // prints 0
        System.out.println(findFirstIndex(numbers4, limit));    // prints -1

        // Variant without break: while loop with found
        System.out.println(findFirstIndexWithFound(numbers1, limit));   // prints 5
        System.out.println(findFirstIndexWithFound(numbers2, limit));   // prints -1
        System.out.println(findFirstIndexWithFound(numbers3, limit));   // prints 0
        System.out.println(findFirstIndexWithFound(numbers4, limit));   // prints -1
    }

    public static int findFirstIndex(int[] numbers, int limit) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > limit) {
                return i;   // leaves the loop and the whole method
            }
        }
        return -1;
    }

    public static int findFirstIndexWithFound(int[] numbers, int limit) {
        boolean found = false;
        int i = 0;
        while (i < numbers.length && !found) {
            if (numbers[i] > limit) {
                found = true;
            } else {
                i++;
            }
        }

        if (found) {
            return i;
        } else {
            return -1;
        }
    }

}
