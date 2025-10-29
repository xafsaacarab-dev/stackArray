package C1230427;

import java.util.Arrays;
import java.util.Scanner;

public class Arraystack<T> {
    private int TOP;
    private static final int default_capacity = 10;
    private T[] stack;

    public static void main(String[] args) {
        Arraystack<Integer> s = new Arraystack<>(5);

        s.push(10);
        s.push(20);
        s.push(30);
        s.push(60);
        s.push(70);

        s.displayArray();
        System.out.println("peek: " + s.peek());
        System.out.println("pop: " + s.pop());
        System.out.println("Top element: " + s.peek());

        s.pop();

        Scanner input = new Scanner(System.in);
        System.out.print("Soo gali numberka la raadinayo: ");
        int num = input.nextInt();
        s.search(num);
    }

    // Default constructor
    public Arraystack() {
        this(default_capacity);
    }

    public Arraystack(int capacity) {
        TOP = 0;
        stack = (T[]) new Object[capacity];
    }

    public int size() {
        return TOP;
    }

    public boolean isEmpty() {
        return TOP == 0;
    }

    private void expand() {
        stack = Arrays.copyOf(stack, stack.length * 2);
    }

    public void push(T element) {
        if (size() == stack.length) {
            expand();
        }
        stack[TOP++] = element;
    }

    public T pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return null;
        }
        T element = stack[--TOP];
        stack[TOP] = null;
        return element;
    }

    public T peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return null;
        }
        return stack[TOP - 1];
    }

    // Search element in stack
    public boolean search(T element) {
        for (int i = 0; i < TOP; i++) {
            if (stack[i].equals(element)) {
                System.out.println(element + " found at position " + i);
                return true;
            }
        }
        System.out.println(element + " not found in stack.");
        return false;
    }

    public void displayArray() {
        T[] current = Arrays.copyOf(stack, TOP);
        System.out.println(Arrays.toString(current));
    }
}
