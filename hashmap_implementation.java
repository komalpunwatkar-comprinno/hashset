import java.util.LinkedList;

public class hashmap_implementation {

    static class MyHashMap<K, V> {

        class Node {
            K key;
            V value;

            Node(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        private int size;
        private LinkedList<Node>[] buckets;

        public MyHashMap(int size) {
            this.size = size;
            buckets = new LinkedList[size];

            for (int i = 0; i < size; i++) {
                buckets[i] = new LinkedList<>();
            }
        }

        private int getIndex(K key) {
            int hash = key.hashCode();
            return Math.abs(hash) % size;
        }

        public void put(K key, V value) {
            int index = getIndex(key);
            LinkedList<Node> bucket = buckets[index];

            for (Node node : bucket) {
                if (node.key.equals(key)) {
                    node.value = value;
                    return;
                }
            }

            bucket.add(new Node(key, value));
        }

        public V get(K key) {
            int index = getIndex(key);
            LinkedList<Node> bucket = buckets[index];

            for (Node node : bucket) {
                if (node.key.equals(key)) {
                    return node.value;
                }
            }

            return null;
        }

        public void remove(K key) {
            int index = getIndex(key);
            LinkedList<Node> bucket = buckets[index];

            bucket.removeIf(node -> node.key.equals(key));
        }

        public void display() {
            for (int i = 0; i < size; i++) {
                System.out.print("Index " + i + ": ");
                for (Node node : buckets[i]) {
                    System.out.print("(" + node.key + "," + node.value + ") -> ");
                }
                System.out.println("null");
            }
        }
    }

    public static void main(String[] args) {
        MyHashMap<String, Integer> map = new MyHashMap<>(5);

        map.put("apple", 10);
        map.put("banana", 20);
        map.put("grape", 30);

        map.display();

        System.out.println("apple: " + map.get("apple"));

        map.put("apple", 50);
        map.remove("banana");

        map.display();
    }
}