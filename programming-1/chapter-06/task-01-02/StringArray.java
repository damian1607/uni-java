class StringArray {

    private String[] array = new String[10];
    private int count = 0;

    public String get(int index) {
        if (isValidIndex(index)) {
            return array[index];
        } else {
            return null;
        }
    }

    public void set(int index, String value) {
        if (isValidIndex(index) && value != null) {
            if (array[index] == null) {
                count++;
            }
            array[index] = value;
        }
    }

    public int add(String value) {
        if (value == null) {
            return -1;
        }

        if (count == array.length) {
            resize();
        }

        for (int i = 0; i < array.length; i++) {
            if (array[i] == null) {
                array[i] = value;
                count++;
                return i;
            }
        }
        return -1;
    }

    public int size() {
        return count;
    }

    public void remove(int index) {
        if (isValidIndex(index) && array[index] != null) {
            array[index] = null;
            count--;
        }
    }

    private void resize() {
        String[] newArray = new String[array.length + array.length / 2];
        for (int i = 0; i < array.length; i++) {
            newArray[i] = array[i];
        }
        array = newArray;
    }

    private boolean isValidIndex(int index) {
        return index >= 0 && index < array.length;
    }
}
