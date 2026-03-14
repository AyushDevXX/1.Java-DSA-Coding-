public class LinkedListWithTailImplementation {
    // create the Node for the Linked List
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static class LinkedList {

        static Node head = null;
        static Node tail = null;

        // function for traversing the LinkedList
        public void traverseLL() {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }

        // function for calculating the size of the linked list
        public int llSize() {
            int size = 0;
            Node temp = head;
            while (temp != null) {
                temp = temp.next;
                size = size + 1;
            }
            return size;
        }

        // inseert in the beginning of the linked list
        public void insertBegin(int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = newNode;
                tail = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
        }

        // insert at the end of the linked list
        public void insertEnd(int data) {
            Node newnNode = new Node(data);
            if (head == null) {
                head = newnNode;
                tail = newnNode;
                return;
            }
            tail.next = newnNode;
            tail = newnNode;
        }

        // insert between with the help of index.
        public void insertBetween(int idx, int data) {
            if (idx == 0) {
                insertBegin(data);
                return;
            }
            int i = 0;
            Node temp = head;
            Node prev = null;
            while (i != idx) {
                prev = temp;
                temp = temp.next;
                i++;
            }
            Node newnNode = new Node(data);
            newnNode.next = prev.next;
            prev.next = newnNode;
        }

        // iterative search: search a key(data) in the linked list and return its index
        public int searchKey(int key) {
            Node temp = head;
            int idx = 0;
            while (temp != null) {
                if (temp.data == key) {
                    return idx;
                }
                idx++;
                temp = temp.next;
            }
            return -1;
        }

        // recursive search in a linked list
        public int helper(Node head, int key) {
            if (head == null) {
                return -1;
            }
            if (head.data == key) {
                return 0;
            }

            int idx = helper(head.next, key);

            if (idx == -1) {
                return -1;
            }
            return idx + 1;
        }

        public int recSearch(int key) {
            return helper(head, key);
        }

        // function for deleting the first node
        public void deleteFirstNode() {
            head = head.next;
        }

        // function for deleting the last node in the linked list
        public void deleteLastNode() {
            Node temp = head;
            Node prev = null;
            while (temp != tail) {
                prev = temp;
                temp = temp.next;
            }
            tail = prev;
            tail.next = null;
        }

        // find and remove nth element from the end of a Linked List
        public void deleteNth(int n) {
            // calculate the size.
            int size = 0;
            Node temp = head;
            while (temp != null) {
                temp = temp.next;
                size++;
            }
            if (n == size) {
                head = head.next;
                return;
            }

            // calculate size - n
            int i = 1;
            // int toFind = size - n;
            // Node prev = head;
            // while (i < toFind) {
            // prev = prev.next;
            // i++;
            // }
            // prev.next = prev.next.next;

            int toFind = size - n + 1;
            Node ptr = head;
            Node prev = null;
            while (i < toFind) {
                prev = ptr;
                ptr = ptr.next;
                i++;
            }
            prev.next = prev.next.next;
        }

        // reversing a Linked List
        public void reverseLL() {
            Node current = head;
            Node prev = null;

            while (current != null) {
                Node nextNode = current.next;
                current.next = prev;
                prev = current;
                current = nextNode;
            }
            head = prev;
        }

        // check if the LinkedList is palinderome or not
        public boolean isPalindrome() {

            // if head is null or only single element present in the linnked list
            if (head == null || head.next == null) {
                return true;
            }

            // finding the middle node
            Node slow = head;
            Node fast = head;
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }

            // reversing the second half
            Node current = slow;
            Node prev = null;
            while (current != null) {
                Node nextNode = current.next;
                current.next = prev;
                prev = current;
                current = nextNode;
            }
            Node rightHead = prev;
            Node leftHead = head;

            // checking the first half is equeal to second half or not
            while (rightHead != null) {
                if (leftHead.data != rightHead.data) {
                    return false;
                }
                leftHead = leftHead.next;
                rightHead = rightHead.next;
            }
            return true;
        }

        // finding the middle Node in the Linked List(this func will return the middle
        // node)
        public Node findMiddle() {
            Node slow = head;
            Node fast = head;
            while (fast != null && fast.next != null) {
                slow = slow.next; // increase slow pointer by one step
                fast = fast.next.next; // increase fast pointer by two steps
            }
            return slow;
        }

        // function to find the cycle in the linked list
        public static boolean isCycle() {
            Node slow = head;
            Node fast = head;
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
                if (slow == fast) {
                    return true;
                }
            }
            return false;
        }

        // function to remove the cycle from the linked list
        public void removeCycle() {
            boolean isCycle = false;

            // first detecting the cycle
            Node slow = head;
            Node fast = head;
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
                if (slow == fast) {
                    isCycle = true;
                    break;
                }
            }

            if (isCycle == false) {
                return;
            }

            // finding the meeting point
            slow = head;
            Node prev = null;
            while (slow != fast) {
                prev = fast;
                slow = slow.next;
                fast = fast.next;
            }
            // removeing the cycle
            prev.next = null;
        }

    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        // ll.insertEnd(10);
        // ll.insertEnd(20);
        // ll.insertEnd(20);
        // ll.insertEnd(10);
        // // ll.insertEnd(40);
        // // ll.insertBetween(0, 888);
        // // System.out.println(ll.llSize());
        // // ll.traverseLL();
        // // System.out.println(ll.recSearch(888));
        // // ll.deleteNth(4);
        // // ll.reverseLL();
        // // System.out.println(ll.findMiddle().data);
        // ll.traverseLL();
        // // ll.deleteFirstNode();
        // // ll.deleteLastNode();
        // ll.traverseLL();
        // // ll.insertEnd(45);
        // ll.traverseLL();
        // // System.out.println(ll.isPalindrome());

        // Creating a linked list with no cycle
        Node head = new Node(1);
        Node second = new Node(2);
        Node third = new Node(3);
        Node fourth = new Node(4);
        Node fifth = new Node(5);
        Node sixth = new Node(6);
        Node seventh = new Node(7);

        head.next = second;
        second.next = third;
        third.next = fourth;
        fourth.next = fifth;
        fifth.next = sixth;
        sixth.next = seventh;
        seventh.next = fourth;

        LinkedList.head = head;

        // Check if there is a cycle in the list
        System.out.println(LinkedList.isCycle());    //prints true
        ll.removeCycle();
        System.out.println(LinkedList.isCycle());   // prints false
        // ll.traverseLL();
    }
}