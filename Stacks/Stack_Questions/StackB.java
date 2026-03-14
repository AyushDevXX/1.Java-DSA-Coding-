import java.util.*;

public class StackB {
    // function for printing the stack
    public static void popAll(Stack<Integer> s){
        while (!s.isEmpty()) {
            System.out.println(s.pop());
        }
    }


    // Recursive function for pushing the element at the bottom of the Stack 
    public static void pushAtBottom(Stack<Integer> s, int data){
        if(s.isEmpty()){
            s.push(data);
            return;
        }
        int top = s.pop();
        pushAtBottom(s, data);
        s.push(top);
    }

    // Recursive function for reversing an Stack
    public static void reverseStack(Stack<Integer> s){
        if(s.isEmpty()){
            return;
        }
        int top = s.pop();
        reverseStack(s);
        pushAtBottom(s, top);
    }
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        int data = 4;
        pushAtBottom(s, data);
        // popAll(s);
        System.out.println("--------------");
        reverseStack(s);
        popAll(s);
    }
}