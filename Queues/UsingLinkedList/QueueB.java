public class QueueB {
    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    static class Queue{

        static Node head = null;
        static Node tail = null;

        public Boolean isEmpty(){
            return head == null && tail == null;
        }

        public void enqueue(int data){
            Node newNode = new Node(data);
            if(isEmpty()){
                head = newNode;
                tail = newNode;
                return;
            }
            tail.next = newNode;
            tail = newNode;
        }

        public int dequeue(){
            if(isEmpty()){
                System.out.println("The Queue is Empty.");
                return -1;
            }
            if (tail == head) {
                int data = head.data;
                head = tail = null;
                return data;
            }
            int data = head.data;
            head = head.next;
            return data;
        }

        public int peek(){
            return head.data;
        }

        public void peekDequeue(){
            if (isEmpty()) {
                System.out.println("the queue is empty");
                return;
            }
            while (!isEmpty()) {
                System.out.println(peek());
                dequeue();
            }
        }
    }
    public static void main(String[] args) {
        Queue q = new Queue();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println(q.dequeue());
        System.out.println(q.dequeue());

        // q.peekDequeue();
    }
}
