package com.umm.strudat.structures;

import java.util.Comparator;

public class CustomArrayList<T> {
    private static final int DEFAULT_CAPACITY = 16;
    private Object[] elements;
    private int size;

    public CustomArrayList() {
        this.elements = new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }

    public CustomArrayList(int initialCapacity) {
        this.elements = new Object[Math.max(4, initialCapacity)];
        this.size = 0;
    }

    public void add(T item) {
        ensureCapacity(size + 1);
        elements[size++] = item;
    }

    @SuppressWarnings("unchecked")
    public T get(int index) {
        checkIndex(index);
        return (T) elements[index];
    }

    public void set(int index, T item) {
        checkIndex(index);
        elements[index] = item;
    }

    @SuppressWarnings("unchecked")
    public T removeAt(int index) {
        checkIndex(index);
        T removed = (T) elements[index];
        for (int i = index; i < size - 1; i++) elements[i] = elements[i + 1];
        elements[--size] = null;
        return removed;
    }

    public boolean remove(T item) {
        int idx = indexOf(item);
        if (idx == -1) return false;
        removeAt(idx);
        return true;
    }

    public int indexOf(T item) {
        for (int i = 0; i < size; i++) {
            if (item == null ? elements[i] == null : item.equals(elements[i])) return i;
        }
        return -1;
    }

    public boolean contains(T item) { return indexOf(item) != -1; }
    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public void clear() {
        for (int i = 0; i < size; i++) elements[i] = null;
        size = 0;
    }

    public CustomArrayList<T> copy() {
        CustomArrayList<T> clone = new CustomArrayList<>(Math.max(DEFAULT_CAPACITY, size));
        for (int i = 0; i < size; i++) clone.add(get(i));
        return clone;
    }

    public void sort(Comparator<T> comparator) {
        if (size <= 1) return;
        Object[] temp = new Object[size];
        mergeSort(0, size - 1, temp, comparator);
    }

    @SuppressWarnings("unchecked")
    private void mergeSort(int left, int right, Object[] temp, Comparator<T> comparator) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(left, mid, temp, comparator);
        mergeSort(mid + 1, right, temp, comparator);

        int i = left, j = mid + 1, k = left;
        while (i <= mid && j <= right) {
            if (comparator.compare((T) elements[i], (T) elements[j]) <= 0) temp[k++] = elements[i++];
            else temp[k++] = elements[j++];
        }
        while (i <= mid) temp[k++] = elements[i++];
        while (j <= right) temp[k++] = elements[j++];
        for (int p = left; p <= right; p++) elements[p] = temp[p];
    }

    private void ensureCapacity(int minCapacity) {
        if (minCapacity <= elements.length) return;
        int newCap = elements.length * 2;
        while (newCap < minCapacity) newCap *= 2;
        Object[] next = new Object[newCap];
        for (int i = 0; i < size; i++) next[i] = elements[i];
        elements = next;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index " + index + " di luar batas [0.." + (size - 1) + "]");
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) sb.append(", ");
            sb.append(elements[i]);
        }
        return sb.append("]").toString();
    }
}
