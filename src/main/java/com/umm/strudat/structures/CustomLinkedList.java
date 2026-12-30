package com.umm.strudat.structures;

public class CustomLinkedList<T> {
    public static class Node<T> {
        public T data;
        public Node<T> prev;
        public Node<T> next;
        public Node(T data) { this.data = data; }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public void addFirst(T data) {
        Node<T> node = new Node<>(data);
        if (head == null) head = tail = node;
        else { node.next = head; head.prev = node; head = node; }
        size++;
    }

    public void addLast(T data) {
        Node<T> node = new Node<>(data);
        if (tail == null) head = tail = node;
        else { tail.next = node; node.prev = tail; tail = node; }
        size++;
    }

    public T removeFirst() {
        if (head == null) return null;
        T data = head.data;
        head = head.next;
        if (head == null) tail = null;
        else head.prev = null;
        size--;
        return data;
    }

    public boolean remove(T target) {
        Node<T> curr = head;
        while (curr != null) {
            boolean match = (target == null) ? (curr.data == null) : target.equals(curr.data);
            if (match) { unlink(curr); return true; }
            curr = curr.next;
        }
        return false;
    }

    public void unlink(Node<T> node) {
        if (node.prev != null) node.prev.next = node.next; else head = node.next;
        if (node.next != null) node.next.prev = node.prev; else tail = node.prev;
        node.prev = null;
        node.next = null;
        size--;
    }

    public boolean contains(T target) {
        Node<T> curr = head;
        while (curr != null) {
            if (target == null ? curr.data == null : target.equals(curr.data)) return true;
            curr = curr.next;
        }
        return false;
    }

    public Node<T> getHead() { return head; }
    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
    public void clear() { head = tail = null; size = 0; }

    public CustomArrayList<T> toArrayList() {
        CustomArrayList<T> list = new CustomArrayList<>(Math.max(4, size));
        Node<T> curr = head;
        while (curr != null) { list.add(curr.data); curr = curr.next; }
        return list;
    }
}
