package project.library_app.Required;

import java.util.ArrayList;
import java.util.List;

// I would use a BST instead of a hash map whenever the application calls for
// order or when ordering matters in the collection. An example of this from the
// project is the Print BST In-Order button, which lists every item
// alphabetically. Since a hash map scatters every item into buckets, we would
// need to sort the items again which costs more time.
//
// A scenario where I would use a hash map instead of a BST is with the ISBN
// Lookup button. Since the lookup function is an exact-key lookup, it would
// return from the hash map in O(1) average time. This is extremely efficient
// and exactly why I used it in my application.
public class BST<E extends Comparable<E>> {

    private static class Node<E> {
        private E element;
        private Node<E> left;
        private Node<E> right;

        public Node(E element) {
            this.element = element;
        }
    }

    private Node<E> root;
    private int size = 0;

    public void insert(E e) {
        root = insert(root, e);
    }

    // Smaller titles go left, equal or bigger titles go right
    private Node<E> insert(Node<E> node, E e) {
        if (node == null) {
            size++;
            return new Node<>(e);
        }

        int comparison = e.compareTo(node.element);
        if (comparison < 0) {
            node.left = insert(node.left, e);
        } else {
            node.right = insert(node.right, e);
        }
        return node;
    }

    public E search(E e) {
        return search(root, e);
    }

    // Goes left or right by title until it finds a match or hits null
    private E search(Node<E> node, E e) {
        if (node == null) {
            return null;
        }

        int comparison = e.compareTo(node.element);
        if (comparison < 0) {
            return search(node.left, e);
        } else if (comparison > 0) {
            return search(node.right, e);
        }
        return node.element;
    }

    // Left, node, right visits every item in alphabetical order with no sort step
    public List<E> inorder() {
        List<E> result = new ArrayList<>();
        inorder(root, result);
        return result;
    }

    private void inorder(Node<E> node, List<E> result) {
        if (node == null) {
            return;
        }
        inorder(node.left, result);
        result.add(node.element);
        inorder(node.right, result);
    }

    public int size() {
        return size;
    }
}
