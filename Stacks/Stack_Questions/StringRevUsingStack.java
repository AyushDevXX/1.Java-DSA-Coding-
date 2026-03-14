import java.util.*;
public class StringRevUsingStack {

    // function for reversing an string using stack
    public static String reverseString(String st){
        Stack<Character> s = new Stack<>();
        int idx = 0;
        while (idx < st.length()) {
            s.push(st.charAt(idx));
            idx ++;
        }

        StringBuilder result = new StringBuilder("");
        while (!s.isEmpty()) {
            char curr = s.pop();
            result = result.append(curr);
        }

        return result.toString();
    }
    public static void main(String[] args) {
        String st = "ayush";
        System.out.println(reverseString(st));
    }
}
