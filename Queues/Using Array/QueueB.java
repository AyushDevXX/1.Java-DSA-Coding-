public class QueueB {
    static class Queue {
        static int arr[];
        static int size;
        static int rear;

        Queue(int n) {
            arr = new int[n];
            size = n;
            rear = -1;
        }

        public boolean isEmpty() {
            return rear == -1;
        }

        public boolean isFull() {
            if (rear == arr.length - 1) {
                return true;
            }
            return false;
        }

        public int peek(){
            if(isEmpty()){
                System.out.println("can't peek in an empty Queue");
                return -1;
            }
            return arr[0];
        }

        public void enqueue(int data) {
            if (isFull()) {
                System.out.println("can't enqueue in a full array");
                return;
            }
            rear++;
            arr[rear] = data;
        }

        public int dequeue(){
            if(isEmpty()){
                System.out.println("can't dequeue from an empty Queue");
                return -1;
            }
            int data = arr[0]; // front element nikaala 
            for(int i = 0; i < rear; i++){    // baanki sabhi elements ko peeche khiskaaya
                arr[i] = arr[i+1];
            }
            rear = rear - 1;
            return data;
        }

    }

    public static void main(String[] args) {
        Queue q = new Queue(5);
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.dequeue();
        }
    }
}