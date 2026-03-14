public class DoublyLinkedListImplementation {

    // static inner node class
    static class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    // static inner doublylinkedlist class
    static class DoublyLinkedList {

        static Node head = null;
        static Node tail = null;

        // function for inserting begin in doubly linked list
        public void insertBegin(int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = newNode;
                tail = newNode;
                return;
            }
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }

        // function for inserting in the end of the doubly linked list
        public void insertEnd(int data) {
            Node newnNode = new Node(data);
            if (tail == null) {
                head = newnNode;
                tail = newnNode;
            } else {
                tail.next = newnNode;
                newnNode.prev = tail;
                tail = newnNode;
            }
        }

        // function for traversing forward
        public void traverseForward() {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }

        // function for traversing backward
        public void traverseBackward() {
            Node temp = tail;
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.prev;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();
        dll.insertBegin(12);
        dll.insertBegin(13);
        dll.insertBegin(14);
        dll.insertBegin(15);
        dll.traverseBackward();
        dll.traverseForward();
        // System.out.println(dll.head.data);
        // System.out.println(dll.head.prev);
        // System.out.println(dll.tail.data);
        // System.out.println(dll.tail.next);
    }
}