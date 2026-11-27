import java.util.EmptyStackException;

public class LinkedListStack<E> {

    private static class Node<E> {
        E data;
        Node<E> next;

        Node(E data, Node<E> next) {
            this.data = data;
            this.next = next;
        }
    }

    private Node<E> top;
    private int size;

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }

    public void push(E item) {
        top = new Node<>(item, top);
        size++;
    }

    public E pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        E item = top.data;
        top = top.next;
        size--;
        return item;
    }

    public E peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return top.data;
    }

    public static void main(String[] args) {
        LinkedListStack<Integer> stack = new LinkedListStack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Top (peek): " + stack.peek()); // 30
        System.out.println("Popped: " + stack.pop());      // 30
        System.out.println("Popped: " + stack.pop());      // 20
        System.out.println("Size: " + stack.size());        // 1
    }
}