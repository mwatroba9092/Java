package com.org;

import java.util.Arrays;

public class Stack<T> {

    private T[] elements;
    private int size;

    private static final int DEFAULT_CAPACITY = 10;

    @SuppressWarnings("unchecked")
    public Stack() {
        this.elements = (T[]) new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }
    
    public void push(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Nie można dodać wartości null do stosu.");
        }
        if (size == elements.length) {
            resize();
        }
        elements[size] = element;
        size++;
    }

    private void resize() {
        int newCapacity = elements.length * 2;

        elements = Arrays.copyOf(elements, newCapacity);
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stos jest pusty! Nie można zdjąć elementu.");
        }
        size--; 
        T valueToReturn = elements[size];
        elements[size] = null; 
        return valueToReturn;
}

    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stos jest pusty! Nie można podejrzeć elementu.");
        }
        return elements[size - 1];
    }
}
