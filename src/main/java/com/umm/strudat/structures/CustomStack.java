package com.umm.strudat.structures;

public class CustomStack<T> {
    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) { this.data = data; }
    }

    private Node<T> top;
    private int size;

    public void push(T item) {
        Node<T> node = new Node<>(item);
        node.next = top;
        top = node;
        size++;
    }

    public T pop() {
        if (top == null) throw new IllegalStateException("Stack kosong.");
        T val = top.data;
        top = top.next;
        size--;
        return val;
    }

    public T peek() { return top == null ? null : top.data; }
    public boolean isEmpty() { return size == 0; }
    public int size() { return size; }

    public String snapshot() {
        StringBuilder sb = new StringBuilder("[TOP-> ");
        Node<T> curr = top;
        boolean first = true;
        while (curr != null) {
            if (!first) sb.append(", ");
            sb.append(curr.data);
            first = false;
            curr = curr.next;
        }
        return sb.append("]").toString();
    }
}
