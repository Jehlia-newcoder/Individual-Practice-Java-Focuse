import java.util.LinkedList;
import java.util.Queue;

public class Queue0 {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<Integer>();

        queue.add(5);
        queue.add(6);
        queue.add(9);

        System.out.println(queue.peek());

        queue.remove();
        System.out.println(queue.peek());
    }
}
