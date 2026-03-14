import java.util.Stack;

public class nextGreaterElementInArray {
    // function for printing the array 
    public static void printArray(int[] arr){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // function for finding nextGreater element of an element in array (with help of a stack)
    public static void nextGreterElement(int[] arr, int[] nextGreater){

        Stack<Integer> s = new Stack<>();

        for(int i = arr.length-1; i >= 0; i--){
            while (!s.isEmpty() && arr[s.peek()] <= arr[i]) {
                s.pop();
            }

            if (s.isEmpty()) {
                nextGreater[i] = -1;
            }else{
                nextGreater[i] = arr[s.peek()];
            }
            s.push(i);
        }
    }
    public static void main(String[] args) {
        int[] arr = {6,8,0,1,3};
        int[] neXtGreater = new int[arr.length];
        printArray(arr);

        nextGreterElement(arr, neXtGreater);

        printArray(neXtGreater);

    }
}
