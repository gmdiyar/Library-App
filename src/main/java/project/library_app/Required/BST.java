package project.library_app.Required;

import java.util.ArrayList;
import java.util.List;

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
