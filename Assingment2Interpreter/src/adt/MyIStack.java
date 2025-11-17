package adt;
public interface MyIStack<T> {
    T pop() throws Exception;
    void push(T v);
    boolean isEmpty();
    String toString();
}
