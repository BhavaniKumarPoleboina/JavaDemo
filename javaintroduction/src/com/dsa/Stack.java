package com.dsa;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.ListIterator;

public class Stack {

    // ------------------------------
    // 1. Stack using Arrays
    // ------------------------------
    static class StackArray {
        int size = 5;
        int top = -1;
        int[] a = new int[size];

        void push(int val) {
            if (top == size - 1) {
                System.out.println("Stack Overflow (Array)");
            } else {
                a[++top] = val;
                System.out.println(val + " pushed (Array)");
            }
        }

        void pop() {
            if (top == -1) {
                System.out.println("Stack Underflow (Array)");
            } else {
                System.out.println(a[top--] + " popped (Array)");
            }
        }

        void display() {
            if (top == -1) {
                System.out.println("Stack is empty (Array)");
                return;
            }
            System.out.print("Stack elements (Array): ");
            for (int i = top; i >= 0; i--) {
                System.out.print(a[i] + " ");
            }
            System.out.println();
        }
    }

    // ------------------------------
    // 2. Stack using Collections (ArrayList)
    // ------------------------------
    static class StackArrayList {
        ArrayList<Integer> st = new ArrayList<>();

        void push(int val) {
            st.add(val);
            System.out.println(val + " pushed (ArrayList)");
        }

        void pop() {
            if (st.isEmpty()) {
                System.out.println("Stack Underflow (ArrayList)");
            } else {
                int val = st.remove(st.size() - 1);
                System.out.println(val + " popped (ArrayList)");
            }
        }

        void display() {
            if (st.isEmpty()) {
                System.out.println("Stack is empty (ArrayList)");
                return;
            }
            System.out.print("Stack elements (ArrayList): ");
            ListIterator<Integer> li = st.listIterator(st.size());
            while (li.hasPrevious()) {
                System.out.print(li.previous() + " ");
            }
            System.out.println();
        }
    }

    // ------------------------------
    // 3. Stack using Collections (Deque) [Recommended]
    // ------------------------------
    static class StackDeque {
        Deque<Integer> stack = new ArrayDeque<>();

        void push(int val) {
            stack.push(val);
            System.out.println(val + " pushed (Deque)");
        }

        void pop() {
            if (stack.isEmpty()) {
                System.out.println("Stack Underflow (Deque)");
            } else {
                System.out.println(stack.pop() + " popped (Deque)");
            }
        }

        void display() {
            if (stack.isEmpty()) {
                System.out.println("Stack is empty (Deque)");
                return;
            }
            System.out.println("Stack elements (Deque): " + stack);
        }
    }

    // ------------------------------
    // Main Method
    // ------------------------------
    public static void main(String[] args) {
        System.out.println("\n--- Stack using Arrays ---");
        StackArray sa = new StackArray();
        sa.push(10);
        sa.push(20);
        sa.push(30);
        sa.display();
        sa.pop();
        sa.display();

        System.out.println("\n--- Stack using ArrayList ---");
        StackArrayList sal = new StackArrayList();
        sal.push(100);
        sal.push(200);
        sal.push(300);
        sal.display();
        sal.pop();
        sal.display();

        System.out.println("\n--- Stack using Deque (Preferred) ---");
        StackDeque sd = new StackDeque();
        sd.push(1000);
        sd.push(2000);
        sd.push(3000);
        sd.display();
        sd.pop();
        sd.display();
    }
}
