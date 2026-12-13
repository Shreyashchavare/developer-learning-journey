package corejava.collections.generics;

public class Pair<K, V> {
    private K key;
    private V value;
    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }
    public K getKey() {
        return key;
    }
    public V getValue() {
        return value;
    }
    public static void main(String[] args) {
        Pair<String, Integer> httpStatus = new Pair<>("OK", 200);
        System.out.println(httpStatus.getKey() + " -> " + httpStatus.getValue());
    }
}
