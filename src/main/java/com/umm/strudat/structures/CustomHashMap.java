package com.umm.strudat.structures;

public class CustomHashMap<K, V> {
    private static class Entry<K, V> {
        final K key;
        V value;
        Entry<K, V> next;
        Entry(K key, V value) { this.key = key; this.value = value; }
    }

    private static final int INITIAL_CAPACITY = 32;
    private static final double LOAD_FACTOR = 0.75;
    private Entry<K, V>[] buckets;
    private int size;

    @SuppressWarnings("unchecked")
    public CustomHashMap() {
        this.buckets = (Entry<K, V>[]) new Entry[INITIAL_CAPACITY];
        this.size = 0;
    }

    private int indexFor(K key, int length) {
        if (key == null) return 0;
        int h = key.hashCode();
        h ^= (h >>> 16);
        return Math.abs(h) % length;
    }

    public V put(K key, V value) {
        if ((double) (size + 1) / buckets.length > LOAD_FACTOR) resize(buckets.length * 2);
        int idx = indexFor(key, buckets.length);
        Entry<K, V> curr = buckets[idx];
        while (curr != null) {
            if (keysEqual(curr.key, key)) {
                V old = curr.value;
                curr.value = value;
                return old;
            }
            curr = curr.next;
        }
        Entry<K, V> newEntry = new Entry<>(key, value);
        newEntry.next = buckets[idx];
        buckets[idx] = newEntry;
        size++;
        return null;
    }

    public V get(K key) {
        int idx = indexFor(key, buckets.length);
        Entry<K, V> curr = buckets[idx];
        while (curr != null) {
            if (keysEqual(curr.key, key)) return curr.value;
            curr = curr.next;
        }
        return null;
    }

    public boolean containsKey(K key) {
        int idx = indexFor(key, buckets.length);
        Entry<K, V> curr = buckets[idx];
        while (curr != null) {
            if (keysEqual(curr.key, key)) return true;
            curr = curr.next;
        }
        return false;
    }

    public V remove(K key) {
        int idx = indexFor(key, buckets.length);
        Entry<K, V> curr = buckets[idx], prev = null;
        while (curr != null) {
            if (keysEqual(curr.key, key)) {
                if (prev == null) buckets[idx] = curr.next;
                else prev.next = curr.next;
                size--;
                return curr.value;
            }
            prev = curr;
            curr = curr.next;
        }
        return null;
    }

    public CustomArrayList<K> keys() {
        CustomArrayList<K> list = new CustomArrayList<>(Math.max(4, size));
        for (int i = 0; i < buckets.length; i++) {
            Entry<K, V> curr = buckets[i];
            while (curr != null) { list.add(curr.key); curr = curr.next; }
        }
        return list;
    }

    public CustomArrayList<V> values() {
        CustomArrayList<V> list = new CustomArrayList<>(Math.max(4, size));
        for (int i = 0; i < buckets.length; i++) {
            Entry<K, V> curr = buckets[i];
            while (curr != null) { list.add(curr.value); curr = curr.next; }
        }
        return list;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    @SuppressWarnings("unchecked")
    public void clear() {
        this.buckets = (Entry<K, V>[]) new Entry[INITIAL_CAPACITY];
        this.size = 0;
    }

    @SuppressWarnings("unchecked")
    private void resize(int newCapacity) {
        Entry<K, V>[] oldBuckets = buckets;
        buckets = (Entry<K, V>[]) new Entry[newCapacity];
        for (int i = 0; i < oldBuckets.length; i++) {
            Entry<K, V> curr = oldBuckets[i];
            while (curr != null) {
                Entry<K, V> next = curr.next;
                int idx = indexFor(curr.key, newCapacity);
                curr.next = buckets[idx];
                buckets[idx] = curr;
                curr = next;
            }
        }
    }

    private boolean keysEqual(K a, K b) { return a == null ? b == null : a.equals(b); }
}
