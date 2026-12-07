package project.library_app.Required;

import project.library_app.App.Exceptions.HistoryEmptyException;
import project.library_app.App.Exceptions.HistoryFullException;

public class BoundedHistoryStack<T> {

    private final T[] items;
    private int size;

    @SuppressWarnings("unchecked")
    public BoundedHistoryStack(int capacity) {
        items = (T[]) new Object[capacity];
    }

    public void push(T item) {
        if (size == items.length) {
            throw new HistoryFullException(items.length);
        }
        items[size++] = item;
    }

    public T pop() {
        if (size == 0) {
            throw new HistoryEmptyException(items.length);
        }
        T item = items[--size];
        items[size] = null;
        return item;
    }

    public T peek() {
        if (size == 0) {
            throw new HistoryEmptyException(items.length);
        }
        return items[size - 1];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == items.length;
    }

    public int size() {
        return size;
    }
}
