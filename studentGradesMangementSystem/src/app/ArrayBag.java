package app;

public class ArrayBag<T> {

    private static final int DEFAULT_CAPACITY = 25;

    private T[] items;
    private int numberOfItems;

    public ArrayBag() {
        this(DEFAULT_CAPACITY);
    }

    @SuppressWarnings("unchecked")
    public ArrayBag(int capacity) {
        if (capacity <= 0) {
            capacity = DEFAULT_CAPACITY;
        }
        items = (T[]) new Object[capacity];
        numberOfItems = 0;
    }

    public boolean add(T item) {
        if (item == null) {
            return false;
        }
        if (isFull()) {
            resize();
        }
        items[numberOfItems] = item;
        numberOfItems++;
        return true;
    }

    public boolean contains(T item) {
        return indexOf(item) != -1;
    }

    public int frequencyOf(T item) {
        int count = 0;
        if (item == null) {
            return 0;
        }
        for (int i = 0; i < numberOfItems; i++) {
            if (items[i].equals(item)) {
                count++;
            }
        }
        return count;
    }

    public boolean remove(T item) {
        if (isEmpty()) {
            return false;
        }
        int index = indexOf(item);
        if (index == -1) {
            return false;
        }
        items[index] = items[numberOfItems - 1];
        items[numberOfItems - 1] = null;
        numberOfItems--;
        return true;
    }

    public int size() {
        return numberOfItems;
    }

    public boolean isEmpty() {
        return numberOfItems == 0;
    }

    private boolean isFull() {
        return numberOfItems == items.length;
    }

    private int indexOf(T item) {
        if (item == null) {
            return -1;
        }
        for (int i = 0; i < numberOfItems; i++) {
            if (items[i].equals(item)) {
                return i;
            }
        }
        return -1;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        T[] bigger = (T[]) new Object[items.length * 2];
        for (int i = 0; i < numberOfItems; i++) {
            bigger[i] = items[i];
        }
        items = bigger;
    }
}
