class StringArrayListTest {

    public static void main(String[] args) {
        // Add and get
        StringArrayList list = new StringArrayList();
        test(0, list.add("A"));
        test("A", list.get(0));

        // Set on a new list
        StringArrayList setList = new StringArrayList();
        setList.set(0, "A");
        test(0, setList.size());
        test(true, setList.get(0) == null);

        // Overwrite
        StringArrayList overwriteList = new StringArrayList();
        overwriteList.add("A");
        test(1, overwriteList.size());                  // size before overwriting
        overwriteList.set(0, "B");
        test("B", overwriteList.get(0));
        test(1, overwriteList.size());                  // size after overwriting

        // Remove
        StringArrayList removeList = new StringArrayList();
        removeList.add("A");
        removeList.remove(0);
        test(true, removeList.get(0) == null);
        test(0, removeList.size());

        // Add null
        StringArrayList nullList = new StringArrayList();
        test(-1, nullList.add(null));
        test(0, nullList.size());

        // Entries move up after remove
        StringArrayList shiftList = new StringArrayList();
        shiftList.add("A");
        shiftList.add("B");
        shiftList.add("C");
        shiftList.remove(1);
        test(2, shiftList.size());
        test("C", shiftList.get(1));
        test(2, shiftList.add("D"));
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
