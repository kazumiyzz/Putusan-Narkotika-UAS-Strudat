package com.umm.strudat.structures;

public class CustomQueue<T> {
    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) { this.data = data; }
    }

    private Node<T> front, rear;
    private int size;

    public void enqueue(T item) {
        Node<T> node = new Node<>(item);
        if (rear == null) front = rear = node;
        else { rear.next = node; rear = node; }
        size++;
    }

    public T dequeue() {
        if (front == null) throw new IllegalStateException("Queue kosong.");
        T val = front.data;
        front = front.next;
        if (front == null) rear = null;
        size--;
        return val;
    }

    public T peek() { return front == null ? null : front.data; }
    public boolean isEmpty() { return size == 0; }
    public int size() { return size; }

    public String snapshot() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> curr = front;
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
