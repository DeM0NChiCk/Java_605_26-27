package interfaces;

public interface Printer {
    void print();
    void scanner(String s);

    default void print(String s) {
        System.out.println(s);
    }
}
