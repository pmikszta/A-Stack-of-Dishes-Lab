package org.example;


public class DishStack {

    private Dish[] stackArray;  // internal array
    private int top;            // index of top item

    public DishStack(int capacity) {
        stackArray = new Dish[capacity];
        top = -1; // empty
    }

    public void push(Dish dish) {
        if (top == stackArray.length - 1) {
             System.out.println("Stack is full, cannot add members: " + dish.description);
            return;
        }
        stackArray[++top] = dish;
    }

    public Dish pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty, Nothing to remove.");
            return null;
        }
        return stackArray[top--];
    }

    public  Dish peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty, as such you cant peek.");
            return null;
        }
        return stackArray[top];
    }

    public int  size() {
        return top + 1;
    }

    private boolean  isEmpty() {
        return top == -1;
    }
}
