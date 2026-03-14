import java.util.*;
public class QueueB {
    public static void main(String[] args) {
        // Queue ya toh LinkedList se banaao ya ArrayDequeue se
        // Queue<Integer> q = new LinkedList<>();
        Queue<Integer> q = new LinkedList<>();
        q.add(10);
        q.add(20);
        q.add(30);

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
}
