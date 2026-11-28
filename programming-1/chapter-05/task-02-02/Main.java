class Main {

    public static void main(String[] args) {
        String[] numbers = {"one", "two", "three", "four", "five"};

        // Forward
        int i = 0;
        while (i < numbers.length) {
            System.out.println(numbers[i]);
            i++;
        }

        // Backward
        int j = numbers.length - 1;
        while (j >= 0) {
            System.out.println(numbers[j]);
            j--;
        }
    }

}
