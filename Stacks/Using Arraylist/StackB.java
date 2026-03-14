import java.util.*;
public class StackB{
    static class stack{
        static ArrayList<Integer> list = new ArrayList<>();

        public boolean isEmpty(){
            return list.size() == 0;
        }

        public void push(int data){
            list.add(data);
        }

        public int pop(){
            if (isEmpty()) {
                return -1;
            }
            int top = list.get(list.size() - 1);
            list.remove(list.size() - 1);
            return top;
        }
        
        public int peek(){
            if(isEmpty()){
                return -1;
            }
            return list.get(list.size() - 1);
        }

        public void print_stack(){
            if (list.size() == 0) {
                System.out.println("can't print the empty stack");
            }
            else{
                for(int i = 0; i < list.size(); i ++){
                    System.out.print(list.get(i) + " ");;
                }
            }
        }

        // first peek the element then delete the element
        public void peek_pop(){
            while(list.size() != 0){
                System.out.println(peek());
                pop();
            }
        }
    }

    public static void main(String[] args) {
        stack s = new stack();
        s.push(8);
        s.push(9);
        s.push(10);
        s.peek_pop();
        s.print_stack();
    }
}