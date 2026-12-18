package project.library_app.Required;

import project.library_app.App.Checkout.Patron;
import java.util.Iterator;
import java.util.NoSuchElementException;

// FIFO queue of patrons waiting on an item, built on my own doubly linked nodes
public class HoldQueue implements Iterable<Patron> {

    private static class Node {
        Patron patron;
        Node prev;
        Node next;

        Node(Patron patron) {
            this.patron = patron;
        }
    }

    private final Node head;
    private final Node tail;
    private int size;

    // Head and tail are empty sentinel nodes so the ends never need null checks
    public HoldQueue() {
        head = new Node(null);
        tail = new Node(null);
        head.next = tail;
        tail.prev = head;
        size = 0;
    }

    // Adds the patron to the back of the line, right before tail
    public void enqueue(Patron p) {
        if (p == null) throw new IllegalArgumentException("Patron cannot be null");

        Node newNode = new Node(p);
        Node before = tail.prev;

        newNode.prev = before;
        newNode.next = tail;
        before.next = newNode;
        tail.prev = newNode;
        size++;
    }

    // Removes and returns the patron at the front of the line
    public Patron dequeue() {
        if (size == 0) {
            throw new NoSuchElementException("Queue is empty");
        }
        Node first = head.next;

        head.next = first.next;
        first.next.prev = head;
        size--;
        return first.patron;
    }

    public Patron peek() {
        if (size == 0) {
            throw new NoSuchElementException("Queue is empty");
        }
        return head.next.patron;
    }

    public boolean contains(Patron p) {
        for (Patron x : this) if (x == p) return true;
        return false;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        head.next = tail;
        tail.prev = head;
        size = 0;
    }

    @Override
    public String toString() {
        String result = "[";
        Node current = head.next;

        while (current != tail) {
            result = result + current.patron;
            if (current.next != tail) {
                result = result + ", ";
            }
            current = current.next;
        }
        return result + "]";
    }

    @Override
    public Iterator<Patron> iterator() { return new HoldIterator(); }

    // Walks from head to tail so the queue works in a for-each loop
    private class HoldIterator implements Iterator<Patron> {
        private Node current = head.next;
        public boolean hasNext() { return current != tail; }
        public Patron next() {
            if (!hasNext()) throw new NoSuchElementException();
            Patron p = current.patron;
            current = current.next;
            return p;
        }
    }
}