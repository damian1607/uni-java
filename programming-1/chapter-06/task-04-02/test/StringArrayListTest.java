package test;

import main.StringArrayList;

public class StringArrayListTest {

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

        // Find the first matching entry
        StringArrayList todoList = new StringArrayList();
        todoList.add("Read");
        todoList.add("Test");
        todoList.add("Read");
        test(0, todoList.indexOf("Read"));              // first occurrence
        test(-1, todoList.indexOf("Submit"));           // not in the list
        todoList.remove(0);
        test(1, todoList.indexOf("Read"));              // second "Read" moved up to index 1

        // Joint check of toArray, clear and isEmpty
        StringArrayList checkList = new StringArrayList();
        test(true, checkList.isEmpty());
        checkList.add("Read");
        checkList.add("Test");
        test(false, checkList.isEmpty());

        String[] entries = checkList.toArray();
        test(2, entries.length);
        test("Read", entries[0]);
        test("Test", entries[1]);

        checkList.clear();
        test(0, checkList.size());
        test(true, checkList.isEmpty());
        test(0, checkList.add("Submit"));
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
