package corejava.collections.generics;

public class Box<T> {
    private T content;

    public void pack(T content) {
        this.content = content;
    }

    public T unpack() {
        return content;
    }

    public static void main(String[] args) {
        Box<String> stringBox = new Box<>();
        stringBox.pack("Backend Developer");
        System.out.println(stringBox.unpack());

        Box<Integer> intBox = new Box<>();
        intBox.pack(2027);
        System.out.println(intBox.unpack());
    }
}
