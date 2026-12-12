import java.util.*;

public class QueueDemo {
    public static void main(String[] args) {
        // FIFO queue
        Queue<String> line = new ArrayDeque<>();
        line.offer("Customer-1");
        line.offer("Customer-2");
        line.offer("Customer-3");
        System.out.println("Peek  : " + line.peek());
        System.out.println("Serve : " + line.poll());
        System.out.println("Left  : " + line);

        // PriorityQueue: smallest element comes out first
        Queue<Integer> pq = new PriorityQueue<>();
        pq.addAll(Arrays.asList(40, 10, 30, 20));
        System.out.print("Min first : ");
        while (!pq.isEmpty()) System.out.print(pq.poll() + " ");
        System.out.println();

        // Max-heap using a Java 8 Comparator
        Queue<Integer> maxPq =
            new PriorityQueue<>(Comparator.reverseOrder());
        maxPq.addAll(Arrays.asList(40, 10, 30, 20));
        System.out.println("Max first : " + maxPq.poll());

        // Deque used as a stack (LIFO)
        Deque<String> history = new ArrayDeque<>();
        history.push("Page1");
        history.push("Page2");
        history.push("Page3");
        System.out.println("Back button -> " + history.pop());
    }
}
