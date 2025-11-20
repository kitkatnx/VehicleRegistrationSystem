package vehicleregistration_oop;

import java.util.LinkedList;

public class HashTable<K, V> {

    private static class Entry<K, V> {
        K key;
        V value;
        Entry(K k, V v) { key = k; value = v; }
    }

    private LinkedList<Entry<K,V>>[] table;
    private int capacity = 50;

    public HashTable() {
        table = new LinkedList[capacity];
    }

    private int hash(K key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    public void put(K key, V value) {
        int index = hash(key);

        if (table[index] == null)
            table[index] = new LinkedList<>();

        for (Entry<K,V> e : table[index]) {
            if (e.key.equals(key)) {
                e.value = value;
                return;
            }
        }
        table[index].add(new Entry<>(key, value));
    }

    public V get(K key) {
        int index = hash(key);
        if (table[index] == null) return null;

        for (Entry<K,V> e : table[index])
            if (e.key.equals(key)) return e.value;

        return null;
    }

    public boolean remove(K key) {
        int index = hash(key);
        if (table[index] == null) return false;

        return table[index].removeIf(e -> e.key.equals(key));
    }

    public LinkedList<V> getAllValues() {
        LinkedList<V> out = new LinkedList<>();
        for (LinkedList<Entry<K,V>> bucket : table)
            if (bucket != null)
                for (Entry<K,V> e : bucket) out.add(e.value);

        return out;
    }
}
