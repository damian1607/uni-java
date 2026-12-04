class StringArray {

    private String[] array = new String[10];

    public String get(int index) {
        if (array[index] != null) {
            return array[index];
        } else {
            return null;
        }
    }

    public void set(int index, String value) {
        if (index < 0 || index > 9) {
            System.out.println("Index is out of range");
        } else {
            if (value.isEmpty()) {
                System.out.println("String must not be empty");
            } else {
                array[index] = value;
            }
        }
    }

    public int size() {
        int count = 0;
        for (String element: array) {
            if (element != null) {
                count++;
            }
        }
        return count;
    }

    public void remove(int index) {
        if (index >= 0 && index < 10) {
            array[index] = null;
        } else {
            System.out.println("Index is out of range");
        }
    }
}
