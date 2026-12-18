package project.library_app.Required;

import java.util.LinkedList;

// Hash table using separate chaining, each bucket is a linked list of entries
public class MyHashMap<K, V> {

    static class Entry<K, V> {
        K key;
        V value;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public String toString() {
            return key + "=" + value;
        }
    }

    private static final double MaxLoadFactor = 0.75;

    private int capacity = 16;
    private int size = 0;
    private LinkedList<Entry<K, V>>[] buckets = createBuckets();

    @SuppressWarnings("unchecked")
    private LinkedList<Entry<K, V>>[] createBuckets() {
        LinkedList<Entry<K, V>>[] newBuckets = new LinkedList[capacity];
        for (int i = 0; i < capacity; i++) {
            newBuckets[i] = new LinkedList<>();
        }
        return newBuckets;
    }

    private int hash(K key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    private Entry<K, V> findEntry(K key) {
        for (Entry<K, V> entry : buckets[hash(key)]) {
            if (entry.key.equals(key)) {
                return entry;
            }
        }
        return null;
    }

    // Updates the key if it exists, otherwise adds it and resizes past 0.75 load
    public void put(K key, V value) {
        Entry<K, V> entry = findEntry(key);
        if (entry != null) {
            entry.value = value;
        } else {
            buckets[hash(key)].add(new Entry<>(key, value));
            size++;
            if (size > capacity * MaxLoadFactor) {
                rehash();
            }
        }
    }

    // Only one bucket gets searched so lookups are O(1) on average
    public V get(K key) {
        Entry<K, V> entry = findEntry(key);
        if (entry == null) {
            return null;
        }
        return entry.value;
    }

    public void remove(K key) {
        Entry<K, V> entry = findEntry(key);
        if (entry != null) {
            buckets[hash(key)].remove(entry);
            size--;
        }
    }

    public boolean containsKey(K key) {
        return findEntry(key) != null;
    }

    public int size() {
        return size;
    }

    // Doubles the bucket count and puts every entry back into its new bucket
    private void rehash() {
        LinkedList<Entry<K, V>>[] oldBuckets = buckets;
        capacity = capacity * 2;
        buckets = createBuckets();
        size = 0;

        for (LinkedList<Entry<K, V>> bucket : oldBuckets) {
            for (Entry<K, V> entry : bucket) {
                put(entry.key, entry.value);
            }
        }
    }
}
