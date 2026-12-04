class StringArrayTest {

    public static void main(String[] args) {
        StringArray stringArray = new StringArray();
        stringArray.set(0, "Hello");
        System.out.println(stringArray.get(0));
        System.out.println(stringArray.size());
        stringArray.remove(0);
        System.out.println(stringArray.size());
    }

    private static void test(String expected, String actual) {
        String result = "Expected: " + expected + " - Actual: " + actual;
        if (expected.equals(actual)) {
            System.out.println("OK" + result);
            } else {
                System.out.println("<> " + result);
        }
    }
}
