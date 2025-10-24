import java.util.Stack;
public class StackExample {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();
        stack.push("Apple");
        stack.push("Banana");
        stack.push("Cherry");
        System.out.println("Stack: " + stack);
        System.out.println("Top Element (peek): " + stack.peek());
        System.out.println("Popped Element: " + stack.pop());
        System.out.println("Is stack empty? " + stack.isEmpty());
        System.out.println("Final Stack: " + stack);
    }
}
