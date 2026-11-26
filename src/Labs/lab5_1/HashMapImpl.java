package Labs.lab5_1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public class HashMapImpl<V> implements HashMap<String, V> {
    private static final int TABLE_SIZE = 300007;
    private static final int A = 31;

    private static class Entry<V> {
        private final String key;
        private V value;

        private Entry(String key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private final ArrayList<LinkedList<Entry<V>>> table =
            new ArrayList<>(TABLE_SIZE);

    public HashMapImpl() {
        for (int i = 0; i < TABLE_SIZE; i++) {
            table.add(null);
        }
    }

    private long hashByString(String value) {
        long hash = 0;
        for (int i = 0; i < value.length(); i++) {
            char ch = value.charAt(i);
            hash = (hash * A + ch) % TABLE_SIZE;
        }
        return hash;
    }

    @Override
    public void put(String key, V value) {
        int index = (int) hashByString(key);
        LinkedList<Entry<V>> chain = table.get(index);

        if (chain == null) {
            chain = new LinkedList<>();
            table.set(index, chain);
        }

        for (Entry<V> entry : chain) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }

        chain.add(new Entry<>(key, value));
    }

    @Override
    public V getValue(String key) {
        int index = (int) hashByString(key);
        LinkedList<Entry<V>> chain = table.get(index);

        if (chain == null) {
            return null;
        }

        for (Entry<V> entry : chain) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }

        return null;
    }

    @Override
    public V delete(String key) {
        int index = (int) hashByString(key);
        LinkedList<Entry<V>> chain = table.get(index);

        if (chain == null) {
            return null;
        }

        Iterator<Entry<V>> iterator = chain.iterator();

        while (iterator.hasNext()) {
            Entry<V> entry = iterator.next();

            if (entry.key.equals(key)) {
                iterator.remove();
                return entry.value;
            }
        }

        return null;
    }
}
