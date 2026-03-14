
public class StackB {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static class Stack {
        static Node head = null;

        // isempty function.
        public boolean isEmpty() {
            if (head == null) {
                return true;
            }
            return false;
        }

        // pushing data in the stack
        public void push(int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
        }

        // popping data from the stack
        public int pop() {
            if (isEmpty()) {
                return -1;
            }
            int top = head.data;
            head = head.next;
            return top;
        }

        // peeking data from the stack
        public int peek() {
            if (isEmpty()) {
                return -1;
            }
            int top = head.data;
            return top;
        }

        // printing the stack
        public void printStack() {
            if (isEmpty()) {
                System.out.println("can't print the empty stack.");
            } 
            else {
                Node temp = head;
                while (temp != null) {
                    System.out.println(temp.data);
                    temp = temp.next;
                }
            }
        }

        // peeking and popping the element from the stack
        public void peek_pop(){
            if (isEmpty()) {
                System.out.println("sorry the stack is empty");
            }
            else{
                while (!isEmpty()) {
                    System.out.println(peek());
                    pop();
                }
            }
        }

    }

    public static void main(String[] args) {
        Stack s = new Stack();
        s.peek_pop();
        s.printStack();
        
    }
}
