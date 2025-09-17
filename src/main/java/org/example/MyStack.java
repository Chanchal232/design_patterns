package org.example;

public class MyStack {

    private int size = 0;
    private Object[] stackElements = new Object[2];
    public boolean isEmpty() {
        return size == 0;
    }

    public void push(Object object) {
        stackElements[size] = object;
        size++;

    }

    public int size() {
        return size;
    }

    public Object pop() {
        return stackElements[--size];

    }

    public Object peek() {
        return stackElements[size-1];
    }
}
