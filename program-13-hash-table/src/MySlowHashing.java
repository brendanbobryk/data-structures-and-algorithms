import java.util.LinkedList;

public class MySlowHashing<K, V> {

    private class Entry {
        K key;
        V value;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private LinkedList<Entry>[] table;
    private int size;

    @SuppressWarnings("unchecked")
    public MySlowHashing(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }

        table = (LinkedList<Entry>[]) new LinkedList<?>[capacity];

        for (int i = 0; i < capacity; i++) {
            table[i] = new LinkedList<>();
        }

        size = 0;
    }

    private int hash(K key) {
        return Math.floorMod(key.hashCode(), table.length);
    }

    // Implement: get
    public V get(K key) {
        int slot = hash(key);

        for (Entry entry : table[slot]) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }

        return null;
    }

    // Implement: containsKey
    public boolean containsKey(K key) {
        int slot = hash(key);

        for (Entry entry : table[slot]) {
            if (entry.key.equals(key)) {
                return true;
            }
        }

        return false;
    }

    // Implement: size
    public int size() {
        return size;
    }

    // Implement: remove
    public V remove(K key) {
        int slot = hash(key);
        Entry found = null;

        for (Entry entry : table[slot]) {
            if (entry.key.equals(key)) {
                found = entry;
                break;
            }
        }

        if (found != null) {
            table[slot].remove(found);
            size--;
            return found.value;
        }

        return null;
    }

    // Implement: put
    public void put(K key, V value, Boolean useEfficient) {
        if (useEfficient) {
            putEfficient(key, value);
        } else {
            putInefficient(key, value);
        }
    }

    // Put - efficient
    private void putEfficient(K key, V value) {
        int slot = hash(key);

        for (Entry entry : table[slot]) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }

        table[slot].addLast(new Entry(key, value));
        size++;
    }

    // Put - inefficient
    private void putInefficient(K key, V value) {
        int slot = hash(key);

        // Inefficient because the repeated get(i) calls traverse the linked list again,
        // making a full bucket search O(b^2) for b entries.
        for (int i = 0; i < table[slot].size(); i++) {
            Entry entry = table[slot].get(i);

            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }

        table[slot].addLast(new Entry(key, value));
        size++;
    }

    // Testing data & outputs
    private static void runTests(boolean useEfficient) {
        MySlowHashing<Integer, String> studentTable = new MySlowHashing<>(8);

        System.out.println("\nEfficient mode: " + useEfficient);
        System.out.println("--------------------------------");

        // Creating collisions by mapping all four keys to bucket 3
        studentTable.put(3, "Brendan", useEfficient);
        studentTable.put(11, "Alex", useEfficient);
        studentTable.put(19, "Sam", useEfficient);
        studentTable.put(27, "Jordan", useEfficient);

        // This key maps to a different bucket
        studentTable.put(2, "Taylor", useEfficient);

        System.out.println("Size after insertions: " + studentTable.size());
        System.out.println("Get 3: " + studentTable.get(3));
        System.out.println("Get 11: " + studentTable.get(11));
        System.out.println("Get 19: " + studentTable.get(19));
        System.out.println("Get 27: " + studentTable.get(27));
        System.out.println("Get 2: " + studentTable.get(2));

        // Updating an existing key should not increase size
        studentTable.put(11, "Alex Updated", useEfficient);
        System.out.println("Updated 11: " + studentTable.get(11));
        System.out.println("Size after update: " + studentTable.size());

        // Test present and missing keys
        System.out.println("Contains 19: " + studentTable.containsKey(19));
        System.out.println("Contains 99: " + studentTable.containsKey(99));
        System.out.println("Get missing key 99: " + studentTable.get(99));

        // Remove an entry from the middle of the collision chain
        System.out.println("Remove 19: " + studentTable.remove(19));
        System.out.println("Contains 19 afterward: "
                + studentTable.containsKey(19));
        System.out.println("Get 27 after removal: " + studentTable.get(27));
        System.out.println("Size after removal: " + studentTable.size());

        // Removing a missing key should not change size
        System.out.println("Remove missing key 99: "
                + studentTable.remove(99));
        System.out.println("Final size: " + studentTable.size());
    }

    public static void main(String[] args) {
        runTests(true); // Uses efficient put
        runTests(false); // Uses inefficient put
    }
}