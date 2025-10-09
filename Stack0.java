import java.util.Stack;

public class Stack0 {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(9);
        stack.push(6);
        stack.push(3);
        System.out.println(stack.peek());

        stack.pop();
        System.out.println(stack.peek());
    }
}
