class StringArrayTest {

    public static void main(String[] args) {
        // First self-checking test
        StringArray wrapper = new StringArray();
        wrapper.set(0, "A");
        test("A", wrapper.get(0));

        // Overwrite
        StringArray overwriteWrapper = new StringArray();
        overwriteWrapper.set(0, "A");
        test(1, overwriteWrapper.size());               // size before overwriting
        overwriteWrapper.set(0, "B");
        test("B", overwriteWrapper.get(0));
        test(1, overwriteWrapper.size());               // size after overwriting

        // Remove
        StringArray removeWrapper = new StringArray();
        removeWrapper.set(0, "A");
        removeWrapper.remove(0);
        test(true, removeWrapper.get(0) == null);
        test(0, removeWrapper.size());

        // Add null
        StringArray nullWrapper = new StringArray();
        test(-1, nullWrapper.add(null));
        test(0, nullWrapper.size());

        // First resize
        String[] titles = {
            "Luke Skywalker",
            "Darth Vader",
            "Princess Leia",
            "Han Solo",
            "Yoda",
            "Obi-Wan Kenobi",
            "Chewbacca",
            "Anakin Skywalker",
            "Padmé Amidala",
            "Lando Calrissian"
        };
        StringArray resizeWrapper = new StringArray();
        for (String title : titles) {
            resizeWrapper.add(title);
        }
        test(10, resizeWrapper.add("Mace Windu"));
        test(11, resizeWrapper.size());
        test("Mace Windu", resizeWrapper.get(10));
        for (int i = 0; i < titles.length; i++) {
            test(titles[i], resizeWrapper.get(i));      // old titles keep their positions
        }
    }

    private static void test(String expected, String actual) {
        String result = "Expected: " + expected + " - Actual: " + actual;
        if (expected.equals(actual)) {
            System.out.println("OK " + result);
        } else {
            System.out.println("<> " + result);
        }
    }

    private static void test(int expected, int actual) {
        String result = "Expected: " + expected + " - Actual: " + actual;
        if (expected == actual) {
            System.out.println("OK " + result);
        } else {
            System.out.println("<> " + result);
        }
    }

    private static void test(boolean expected, boolean actual) {
        String result = "Expected: " + expected + " - Actual: " + actual;
        if (expected == actual) {
            System.out.println("OK " + result);
        } else {
            System.out.println("<> " + result);
        }
    }
}
