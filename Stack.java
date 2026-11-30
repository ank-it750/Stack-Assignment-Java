package StackAssignment;

public class Stack {

    private Node top;
    private int count = 0;

    // Insert an element
    public void push(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        count++;
    }

    // Remove the top element
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }

        int data = top.data;
        top = top.next;
        count--;
        return data;
    }

    // Return the top element
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }

        return top.data;
    }

    // Check whether the stack is empty
    public boolean isEmpty() {
        return top == null;
    }

    // Return the number of elements
    public int size() {
        return count;
    }

    // Display all elements
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        Node temp = top;

        while (temp != null) {
            System.out.print(temp.data);

            if (temp.next != null) {
                System.out.print(" -> ");
            }

            temp = temp.next;
        }

        System.out.println();
    }

    // Challenge 1: Reverse a string
    public static String reverseString(String str) {
        Stack s = new Stack();

        for (int i = 0; i < str.length(); i++) {
            s.push(str.charAt(i));
        }

        StringBuilder reversed = new StringBuilder();

        while (!s.isEmpty()) {
            reversed.append((char) s.pop());
        }

        return reversed.toString();
    }

    // Challenge 2: Check palindrome
    public static boolean isPalindrome(String str) {
        return str.equals(reverseString(str));
    }

    // Challenge 3: Reverse a stack
    public void reverseStack() {
        Stack temp = new Stack();

        while (!isEmpty()) {
            temp.push(pop());
        }

        top = temp.top;
        count = temp.count;
    }

    // Challenge 4: Find the middle element
    public int findMiddle() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }

        Node slow = top;
        Node fast = top;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow.data;
    }
}