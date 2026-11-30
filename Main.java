package StackAssignment;

public class Main {
    public static void main(String[] args) {

        Stack s = new Stack();

        System.out.println("=== STACK OPERATIONS ===");

        s.push(10);
        System.out.println("10 inserted");

        s.push(20);
        System.out.println("20 inserted");

        s.push(30);
        System.out.println("30 inserted");

        System.out.print("Stack: ");
        s.display();

        System.out.println("Peek: " + s.peek());

        System.out.println(s.pop() + " removed");

        System.out.print("Stack: ");
        s.display();

        System.out.println("Size: " + s.size());
        System.out.println("Is Empty: " + s.isEmpty());

        System.out.println(s.pop() + " removed");
        System.out.println(s.pop() + " removed");

        System.out.println("Is Empty: " + s.isEmpty());

        s.pop();

        System.out.println("\n=== ADDITIONAL CHALLENGES ===");

        // Challenge 1
        System.out.println("Original String: HELLO");
        System.out.println("Reversed String: "
                + Stack.reverseString("HELLO"));

        // Challenge 2
        System.out.println("Is MADAM a palindrome? "
                + Stack.isPalindrome("MADAM"));

        System.out.println("Is HELLO a palindrome? "
                + Stack.isPalindrome("HELLO"));

        // Challenge 3
        s.push(10);
        s.push(20);
        s.push(30);

        System.out.print("Original Stack: ");
        s.display();

        s.reverseStack();

        System.out.print("Reversed Stack: ");
        s.display();

        // Challenge 4
        System.out.println("Middle Element: "
                + s.findMiddle());

        // Additional edge cases
        System.out.println("\n=== EDGE CASES ===");

        Stack empty = new Stack();
        empty.peek();
        empty.display();

        empty.push(50);
        System.out.println("Single Element Middle: "
                + empty.findMiddle());

        empty.reverseStack();
        empty.display();

        System.out.println("Empty String Palindrome: "
                + Stack.isPalindrome(""));
    }
}