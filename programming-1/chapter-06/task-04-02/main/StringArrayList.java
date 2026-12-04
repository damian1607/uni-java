package main;

import java.util.ArrayList;

public class StringArrayList {

    private ArrayList<String> list = new ArrayList<>();

    public int add(String value) {
        if (value == null) {
            return -1;
        }
        list.add(value);
        return list.size() - 1;
    }

    public String get(int index) {
        if (isValidIndex(index)) {
            return list.get(index);
        } else {
            return null;
        }
    }

    public void set(int index, String value) {
        if (isValidIndex(index) && value != null) {
            list.set(index, value);
        }
    }

    public void remove(int index) {
        if (isValidIndex(index)) {
            list.remove(index);
        }
    }

    public int size() {
        return list.size();
    }

    public int indexOf(String value) {
        return list.indexOf(value);
    }

    public void clear() {
        list.clear();
    }

    public String[] toArray() {
        return list.toArray(new String[0]);
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    private boolean isValidIndex(int index) {
        return index >= 0 && index < list.size();
    }
}
