import java.util.*;
public class UsingTwoStacks{
    static class Queue{
        static Stack<Integer> s1 = new Stack<>();
        static Stack<Integer> s2 = new Stack<>();

        // Checking isEmpty
        public boolean isEmpty(){
            return s1.isEmpty();
        }

        // Add elements in queue
        public void Add(int data){
            if(s1.isEmpty()){  // stack khali hai toh directly s1 mai push kar do.
                s1.push(data);
            }else{
                while (!s1.isEmpty()) {   // s1 ke saare elements s2 mai push karo.
                    s2.push(s1.pop());
                }
                s1.push(data);  // data s1 mai push karo.
                while (!s2.isEmpty()) {
                    s1.push(s2.pop());    // fir s2 mai se s1 mai dobaara transfer karo
                }
            }
        }
        
        // remove elements from the stack.
        public int remove(){
            if(s1.isEmpty()){
                System.out.println("Queue is Empty...");
                return -1;
            }
            return s1.pop();
        }

        // peek in the queue
        public int peek(){
            if (isEmpty()) {
                System.out.println("Queue is Empty...");
            }
            return s1.peek();
        }

    }
    public static void main(String[] args) {
        Queue q = new Queue();
        q.Add(1);
        q.Add(2);
        q.Add(3);

        while (!q.isEmpty()) {
           System.out.println( q.peek());
           q.remove();
        }
        
    }
}