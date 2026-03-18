import java.util.*;

class MyGenericArrayStack<E> {
    private E[] elements;
    private int currentSize;

    public MyGenericArrayStack() {
        elements = (E[]) new Object[10];
    }

    public void push(E value) {
        if (currentSize >= elements.length) {
            elements = Arrays.copyOf(elements, 2 * elements.length);
        }
        elements[currentSize] = value;
        currentSize++;
    }

    public E pop() {
        currentSize--;
        return (E) elements[currentSize]; //cast causees 'unchecked' warning
    }

    public int size() {
        return currentSize;
    }
}

public class MyGenericArrayStackDemo {
    public static void main(String[] args) {
        MyGenericArrayStack<String>countdown = new MyGenericArrayStack<>();
        for (int i = 0; i <= 10; i++) {
            countdown.push(i+"Element");
        }
        while (countdown.size() > 0) {
            System.out.println(countdown.pop());
        }
    }
}

//we are basically wasting memory, we are creting huge arrays but only using 10 items
/** each chunk of memeory in bytes to save is called a node**/