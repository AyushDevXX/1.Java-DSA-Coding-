public class QueueB {
    static class Queue {
        static int arr[];
        static int size;
        static int rear;
        static int front;

        Queue(int n) {
            arr = new int[n];
            size = n;
            rear = -1;
            front = -1;
        }

        public boolean isEmpty() {
            return rear == -1 && front == -1;
        }

        public boolean isFull() {
            if((rear+1) % size == front){
                return true;
            }
            return false;
        }

        public int peek(){
            if(isEmpty()){
                System.out.println("can't peek in an empty Queue");
                return -1;
            }
            return arr[front];
        }

        public void enqueue(int data) {
            if (isFull()) {
                System.out.println("can't enqueue in a full array");
                return;
            }
            if(front == -1){  // jab pehli baar element ko add kar rahe hai toh front ko bhi 0 set karo.
                front = 0;
            }
            rear = (rear + 1) % size;
            arr[rear] = data;
        }

        public int dequeue(){
            if(isEmpty()){
                System.out.println("can't dequeue from an empty Queue");
                return -1;
            }
            int result = arr[front];
            // last element delete
            if(rear == front){
                rear = front = - 1;
            }else{
                front = (front + 1) % size;
            }
            return result;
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