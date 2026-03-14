import java.util.*;
public class DoubleEndedQueue{
    public static void main(String[] args) {
        // dequeue is an interface in java
        // deque have methods like
        // addFirst()
        // addLast()
        // removeFirst()
        // removeLast()
        // getfirst() -> peeking
        // getLast() -> peeking
        Deque <Integer> deque = new LinkedList<>();
        deque.addFirst(1);
        deque.addFirst(2);
        deque.addFirst(3);
        System.out.println(deque);
        deque.removeFirst();
        System.out.println(deque);
    }
}