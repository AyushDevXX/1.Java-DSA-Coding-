import java.util.*;
public class InterleaveTwoHalves {

    public static void InterLeave(Queue<Integer> q){
        Queue<Integer> firstHalf = new LinkedList<>();

        // queue ka initial size calculate karke variable mai store karlo. 
        // (because (iterations mai element removal se) beech mai size change hota rehta hai)
        int size = q.size(); 

        // queue ke aadhe elements firsthalf mai transfer karo
        for(int i = 0; i < size/2; i ++){
            firstHalf.add(q.remove());
        }

        // queue orr firsthalf ke remaining elements ko alternately add karo.
        while (!firstHalf.isEmpty()) {
            q.add(firstHalf.remove());
            q.add(q.remove());
        }
    }
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);
        q.add(9);
        q.add(10);

        InterLeave(q);

        while (!q.isEmpty()) {
            System.out.print(q.peek() + " ");
            q.remove();
        }
    }
}
