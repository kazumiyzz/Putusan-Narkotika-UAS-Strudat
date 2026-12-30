package com.umm.strudat.structures;

import java.util.Comparator;

public class CustomMinHeap<T> {
    private final CustomArrayList<T> heap;
    private final Comparator<T> comparator;

    public CustomMinHeap(Comparator<T> comparator) {
        this.heap = new CustomArrayList<>();
        this.comparator = comparator;
    }

    public void insert(T item) {
        heap.add(item);
        siftUp(heap.size() - 1);
    }

    public T extractMin() {
        if (heap.isEmpty()) throw new IllegalStateException("MinHeap kosong.");
        T min = heap.get(0);
        T last = heap.removeAt(heap.size() - 1);
        if (!heap.isEmpty()) {
            heap.set(0, last);
            siftDown(0);
        }
        return min;
    }

    public T peek() { return heap.isEmpty() ? null : heap.get(0); }
    public boolean isEmpty() { return heap.isEmpty(); }
    public int size() { return heap.size(); }

    private void siftUp(int idx) {
        while (idx > 0) {
            int parent = (idx - 1) / 2;
            if (comparator.compare(heap.get(idx), heap.get(parent)) < 0) {
                swap(idx, parent);
                idx = parent;
            } else break;
        }
    }

    private void siftDown(int idx) {
        int n = heap.size();
        while (true) {
            int left = 2 * idx + 1, right = 2 * idx + 2, smallest = idx;
            if (left < n && comparator.compare(heap.get(left), heap.get(smallest)) < 0) smallest = left;
            if (right < n && comparator.compare(heap.get(right), heap.get(smallest)) < 0) smallest = right;
            if (smallest != idx) { swap(idx, smallest); idx = smallest; } else break;
        }
    }

    private void swap(int i, int j) {
        T tmp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, tmp);
    }
}
